package auth;

import tools.Tool;
import tools.ToolService;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class ClientAuthentification {

    public static void main(String[] args) {
        try {

            // Connexion serveur auth
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 2000);

            AuthentificationService authService =
                    (AuthentificationService) registry.lookup("AuthService");

            // Connexion serveur tools
            ToolService toolService =
                    (ToolService) Naming.lookup("rmi://localhost:2000/ToolService");

            Scanner sc = new Scanner(System.in);
            String jeton = null;

            while (true) {

                System.out.println("\n===== MENU =====");
                System.out.println("1 - Inscription");
                System.out.println("2 - Connexion");
                System.out.println("3 - Déclarer outil");
                System.out.println("4 - Liste outils");
                System.out.println("0 - Quitter");
                System.out.print("Choix : ");

                int choix = sc.nextInt();
                sc.nextLine();

                if (choix == 1) {
                    int id = authService.inscrire("usager");
                    System.out.println("Carte : " + id);
                    System.out.println("Code : CODE" + id);
                }

                if (choix == 2) {
                    System.out.print("Id carte : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Code : ");
                    String code = sc.nextLine();

                    jeton = authService.connecter(id, code);

                    if (jeton != null) {
                        System.out.println("Connexion OK");
                        System.out.println("Jeton = " + jeton);
                    } else {
                        System.out.println("Connexion échouée");
                    }
                }

                if (choix == 3) {
                    if (jeton == null) {
                        System.out.println("⚠ Connecte-toi d'abord !");
                        continue;
                    }

                    System.out.print("Nom outil : ");
                    String name = sc.nextLine();

                    System.out.print("Catégorie : ");
                    String cat = sc.nextLine();

                    Tool tool = new Tool(
                            name,
                            cat,
                            "usage",
                            "description",
                            2.0,
                            "30cm",
                            1
                    );

                    int qr = toolService.declareTool(jeton, tool);
                    System.out.println("Outil déclaré QR = " + qr);
                }

                if (choix == 4) {
                    List<Tool> tools = toolService.listTools();
                    System.out.println("\n--- LISTE OUTILS ---");
                    for (Tool t : tools) {
                        System.out.println(t);
                    }
                }

                if (choix == 0) {
                    System.out.println("Au revoir");
                    break;
                }
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

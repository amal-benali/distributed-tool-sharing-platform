package tools;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainToolServer {

    public static void main(String[] args) {
        try {

            // se connecter au registry déjà lancé par AuthServer
            Registry registry = LocateRegistry.getRegistry("localhost", 2000);

            ToolService service = new ToolServiceImpl();

            registry.rebind("ToolService", service);

            System.out.println("✅ Serveur Tool lancé");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package auth;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainServeur {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(2000);

            ServeurAuthentification serveur =
                    new ServeurAuthentification();

            registry.rebind("AuthService", serveur);

            System.out.println("✅ Serveur d’authentification lancé");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package auth;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ServeurAuthentification extends UnicastRemoteObject
        implements AuthentificationService {

    private Map<Integer, String> usagers; // idCarte → code
    private Map<String, Integer> jetons;  // jeton → idCarte
    private int compteurCarte;

    protected ServeurAuthentification() throws RemoteException {
        usagers = new HashMap<>();
        jetons = new HashMap<>();
        compteurCarte = 1;
    }

    @Override
    public int inscrire(String nom) throws RemoteException {
        int idCarte = compteurCarte++;
        String code = "CODE" + idCarte;

        usagers.put(idCarte, code);
        System.out.println("Inscription : carte " + idCarte);

        return idCarte;
    }

    @Override
    public String connecter(int idCarte, String code) throws RemoteException {
        if (usagers.containsKey(idCarte)
                && usagers.get(idCarte).equals(code)) {

            String jeton = UUID.randomUUID().toString();
            jetons.put(jeton, idCarte);

            System.out.println("Connexion OK : carte " + idCarte);
            System.out.println("Jeton généré : " + jeton);

            return jeton;
        }

        System.out.println("Connexion refusée : carte " + idCarte);
        return null;
    }

    @Override
    public boolean verifierJeton(String jeton) throws RemoteException {
        return jetons.containsKey(jeton);
    }
}

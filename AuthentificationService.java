package auth;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AuthentificationService extends Remote {

    // Inscription d’un usager
    int inscrire(String nom) throws RemoteException;

    // Connexion d’un usager
    String connecter(int idCarte, String code) throws RemoteException;

    // Vérification du jeton (pour les autres serveurs plus tard)
    boolean verifierJeton(String jeton) throws RemoteException;
}

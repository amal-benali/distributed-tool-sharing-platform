package tools;

import auth.AuthentificationService;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class ToolServiceImpl extends UnicastRemoteObject implements ToolService {

    private final ToolRepository repository;
    private final AuthentificationService authService;

    public ToolServiceImpl() throws Exception {
        super();
        this.repository = new ToolRepository();

        // Connexion au serveur d'authentification (V1) sur le port 2000
        this.authService = (AuthentificationService)
                Naming.lookup("rmi://localhost:2000/AuthService");
    }

    @Override
    public int declareTool(String token, Tool tool) throws RemoteException {
        if (!authService.verifierJeton(token)) {
            throw new RemoteException("Utilisateur non authentifié !");
        }
        return repository.save(tool);
    }

    @Override
    public List<Tool> listTools() throws RemoteException {
        return repository.findAll();
    }

    @Override
    public List<Tool> listAvailableTools() throws RemoteException {
        return repository.findAvailable();
    }

    @Override
    public List<Tool> listToolsByCategory(String category) throws RemoteException {
        return repository.findByCategory(category);
    }

    @Override
    public Tool getToolByQrId(int qrId) throws RemoteException {
        return repository.findByQrId(qrId);
    }
}

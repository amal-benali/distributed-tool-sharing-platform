package tools;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ToolService extends Remote {

    int declareTool(String token, Tool tool) throws RemoteException;

    List<Tool> listTools() throws RemoteException;

    List<Tool> listAvailableTools() throws RemoteException;

    List<Tool> listToolsByCategory(String category) throws RemoteException;

    Tool getToolByQrId(int qrId) throws RemoteException;
}

package tools;

import java.util.*;

public class ToolRepository {

    private final Map<Integer, Tool> toolsByQrId = new HashMap<>();

    private int nextToolId = 1;
    private int nextQrId = 1000;

    public synchronized int save(Tool tool) {

        tool.setToolId(nextToolId++);
        tool.setQrId(nextQrId++);

        toolsByQrId.put(tool.getQrId(), tool);

        return tool.getQrId();
    }

    public synchronized List<Tool> findAll() {
        return new ArrayList<>(toolsByQrId.values());
    }

    public synchronized List<Tool> findAvailable() {
        List<Tool> result = new ArrayList<>();
        for (Tool t : toolsByQrId.values()) {
            if (t.getStatus() == ToolStatus.AVAILABLE) {
                result.add(t);
            }
        }
        return result;
    }

    public synchronized List<Tool> findByCategory(String category) {
        List<Tool> result = new ArrayList<>();
        for (Tool t : toolsByQrId.values()) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                result.add(t);
            }
        }
        return result;
    }

    public synchronized Tool findByQrId(int qrId) {
        return toolsByQrId.get(qrId);
    }
}

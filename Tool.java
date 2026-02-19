package tools;

import java.io.Serializable;

public class Tool implements Serializable {

    private static final long serialVersionUID = 1L;

    private int toolId;
    private int qrId;
    private String name;
    private String category;
    private String usage;
    private String description;
    private double weightKg;
    private String dimensions;
    private ToolStatus status;
    private int ownerCardId;

    public Tool() {
        // constructeur vide
    }

    public Tool(String name, String category, String usage,
                String description, double weightKg,
                String dimensions, int ownerCardId) {

        this.name = name;
        this.category = category;
        this.usage = usage;
        this.description = description;
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.ownerCardId = ownerCardId;
        this.status = ToolStatus.AVAILABLE;
    }

    public int getToolId() { return toolId; }
    public void setToolId(int toolId) { this.toolId = toolId; }

    public int getQrId() { return qrId; }
    public void setQrId(int qrId) { this.qrId = qrId; }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUsage() { return usage; }
    public String getDescription() { return description; }
    public double getWeightKg() { return weightKg; }
    public String getDimensions() { return dimensions; }

    public ToolStatus getStatus() { return status; }
    public void setStatus(ToolStatus status) { this.status = status; }

    public int getOwnerCardId() { return ownerCardId; }

    @Override
    public String toString() {
        return "QR=" + qrId +
                " | Name=" + name +
                " | Category=" + category +
                " | Status=" + status;
    }
}


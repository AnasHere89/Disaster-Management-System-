package semproject;

public class  ResourceRequest {
    private String type;
    private String name;
    private int quantity;
    private String priority;
    private String status;

    public ResourceRequest(String type, String name, int quantity, String priority) {
        this.type = type;
        this.name = name;
        this.quantity = quantity;
        this.priority = priority;
        this.status = "Pending";
    }

    public String getType() { return type; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "[Type: " + type + ", Name: " + name + ", Qty: " + quantity +
                ", Priority: " + priority + ", Status: " + status + "]";
    }
}

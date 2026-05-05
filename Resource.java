package semproject;

public class Resource {
    String type;
    String name;
    int quantity;

    public Resource(String type, String name, int quantity) {
        this.type = type;
        this.name = name;
        this.quantity = quantity;
    }

    public String toString() {
        return type + ": " + name + " | Quantity: " + quantity;
    }
}


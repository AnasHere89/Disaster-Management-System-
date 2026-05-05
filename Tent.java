package semproject;

public class Tent {
    private int capacity;
    private int quantity;

    public Tent(int quantity, int capacity) {
        this.quantity = quantity;
        this.capacity = capacity;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Tent: " + quantity + " (Capacity: " + capacity + ")";
    }
}

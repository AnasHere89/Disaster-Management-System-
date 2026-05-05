package semproject;

public class Medicines {

    private String name;
    private int quantity;

    public Medicines(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Medicines)) return false;
        Medicines other = (Medicines) obj;
        return this.name.equalsIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "Medicine: " + name + " (Quantity: " + quantity + ")";
    }
}

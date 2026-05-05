package semproject;

public class Inventory {

    CustomLinkedList<Medicines> medicines;
    CustomLinkedList<Tent> tents;

    public Inventory() {
        medicines = new CustomLinkedList<>();
        tents = new CustomLinkedList<>();
    }

    public void addMedicine(String name, int quantity) {

        medicines.add(new Medicines(name, quantity));
    }

    public void addTent(int quantity, int capacity) {

        tents.add(new Tent(quantity, capacity));
    }

    public boolean processRequest(ResourceRequest req) {

        if (req.getType().equalsIgnoreCase("Medicine")) {
            return reduceMedicine(req.getName(), req.getQuantity());
        } else if (req.getType().equalsIgnoreCase("Tent")) {
            return reduceTent(req.getQuantity());
        }
        return false;
    }

    public boolean reduceMedicine(String name, int quantity) {
        Node<Medicines> current = medicines.getHead();
        while (current != null) {
            Medicines med = current.data;
            if (med.getName().equalsIgnoreCase(name)) {
                if (med.getQuantity() >= quantity) {
                    med.setQuantity(med.getQuantity() - quantity);
                    return true;
                } else {
                    return false; // not enough quantity
                }
            }
            current = current.next;
        }
        return false;
    }

    public boolean reduceTent(int quantity) {
        Node<Tent> current = tents.getHead();
        while (current != null) {
            Tent tent = current.data;
            if (tent.getQuantity() >= quantity) {
                tent.setQuantity(tent.getQuantity() - quantity);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayInventory() {
        boolean isEmpty = true;

        if (!medicines.isEmpty()) {
            System.out.println("Medicines:");
            medicines.display();
            isEmpty = false;
        } else {
            System.out.println("No medicines in inventory.");
        }

        if (!tents.isEmpty()) {
            System.out.println("Tents:");
            tents.display();
            isEmpty = false;
        } else {
            System.out.println("No tents in inventory.");
        }

        if (isEmpty) {
            System.out.println("Inventory is completely empty.");
        }
    }
}

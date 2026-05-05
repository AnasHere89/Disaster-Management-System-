package semproject;

import java.util.List;
import java.util.Scanner;

public class Admin {

    Inventory inventory = new Inventory();
    private final String adminUsername = "admin";
    private final String adminPassword = "pass";

    public boolean login(String username, String password) {
        return adminUsername.equals(username) && adminPassword.equals(password);
    }

    public void addMedicine() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter medicine name: ");
        String name = sc.nextLine();
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        inventory.addMedicine(name, quantity);
    }

    public void addTent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.println("Enter capacity: ");
        int capacity = sc.nextInt();
        inventory.addTent(quantity, capacity);
    }

    public void addResources() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Add 1. Medicine  2. Tent: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            addMedicine();
        } else if (choice == 2) {
            addTent();
        }
    }

    public void viewInventory() {
        inventory.displayInventory();
    }

    public void viewDisasterReports() {
        List<DisasterReport> reports = QueueUserManagement.reports.getAll();
        if (reports.isEmpty()) {
            System.out.println("No disaster reports available.");
            return;
        }
        System.out.println("Disaster Reports:");
        int count = 1;
        for (DisasterReport report : reports) {
            System.out.println(count + ". " + report);
            count++;
        }
    }

    public void assignReportToVolunteer() {
        List<DisasterReport> reports = QueueUserManagement.reports.getAll();
        if (reports.isEmpty()) {
            System.out.println("No reports available to assign.");
            return;
        }

        System.out.println("Available reports to assign:");
        int count = 1;
        for (DisasterReport report : reports) {
            System.out.println(count + ". " + report);
            count++;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Choose a report number to assign: ");
        int reportIndex = sc.nextInt();
        sc.nextLine();

        if (reportIndex < 1 || reportIndex > reports.size()) {
            System.out.println("Invalid report selection.");
            return;
        }

        DisasterReport selectedReport = reports.get(reportIndex - 1);
        System.out.println("Enter volunteer name to assign: ");
        String volunteerName = sc.nextLine();

        Volunteer volunteer = QueueUserManagement.getVolunteer(volunteerName);
        if (volunteer != null) {
            volunteer.assignReport(selectedReport);
            System.out.println("Report assigned successfully.");
        } else {
            System.out.println("Volunteer not found.");
        }
    }

    public void handleVolunteerResponse(Volunteer volunteer) {
        volunteer.viewAssignedReports();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the report number to accept/reject: ");
        int reportIndex = sc.nextInt();
        System.out.print("Do you accept the report? (yes/no): ");
        String response = sc.next();

        boolean accept = response.equalsIgnoreCase("yes");
        volunteer.acceptOrRejectReport(reportIndex, accept);
    }

    public void receiveReports(DisasterReport report) {
        QueueUserManagement.reports.enqueue(report);
        System.out.println("Disaster report received and added.");
    }

    public void ViewReports() {
        List<DisasterReport> reports = QueueUserManagement.reports.getAll();
        if (reports.isEmpty()) {
            System.out.println("No reports found.");
            return;
        }
        System.out.println("Disaster Reports:");
        int count = 1;
        for (DisasterReport report : reports) {
            System.out.println(count + ". " + report);
            count++;
        }
    }

    public void viewVictims() {
        List<Victim> victims = QueueUserManagement.victimQueue.getAll();
        if (victims.isEmpty()) {
            System.out.println("No victims found.");
            return;
        }
        System.out.println("Victims:");
        int count = 1;
        for (Victim victim : victims) {
            System.out.println(count + ". " + victim);
            count++;
        }
    }

    public void viewVolunteers() {
        List<Volunteer> volunteers = QueueUserManagement.volunteerQueue.getAll();
        if (volunteers.isEmpty()) {
            System.out.println("No volunteers found.");
            return;
        }
        System.out.println("List of Volunteers:");
        int count = 1;
        for (Volunteer volunteer : volunteers) {
            System.out.println(count + ". " + volunteer.getName());
            count++;
        }
    }

    public void viewAllVictimRequests() {
        List<Victim> victims = QueueUserManagement.victimQueue.getAll();
        System.out.println("\n--- All Victim Resource Requests ---");
        for (Victim victim : victims) {
            System.out.println("\nVictim: " + victim.getName());
            for (ResourceRequest req : victim.getRequests()) {
                System.out.println(req);
            }
        }
    }

    public void recieveReports(DisasterReport report) {
        QueueUserManagement.reports.enqueue(report);
        System.out.println("Disaster report received and added.");
    }

    private static int getPriorityValue(String priority) {
        return switch (priority.toLowerCase()) {
            case "high" -> 3;
            case "medium" -> 2;
            case "low" -> 1;
            default -> 0; // if null or unknown
        };
    }


    public void processResourceRequests() {
        List<ResourceRequest> requests = QueueUserManagement.resourceRequestQueue.getAll();
        if (requests.isEmpty()) {
            System.out.println("No resource requests found.");
            return;
        }

        requests.sort((r1, r2) -> Integer.compare(
                getPriorityValue(r2.getPriority()),
                getPriorityValue(r1.getPriority())
        ));


        for (ResourceRequest req : requests) {
            System.out.println("Processing: " + req);
            boolean approved = inventory.processRequest(req);
            req.setStatus(approved ? "Approved" : "Rejected");
            System.out.println("Status: " + req.getStatus());
        }

        QueueUserManagement.resourceRequestQueue.clear();
    }


    public void reviewRequests() {
        List<Victim> victims = QueueUserManagement.victimQueue.getAll();

        for (Victim victim : victims) {
            for (ResourceRequest req : victim.getRequests()) {
                if (req.getStatus().equalsIgnoreCase("Pending")) {
                    boolean approved = inventory.processRequest(req);
                    if (approved) {
                        req.setStatus("Approved");
                        System.out.println("Approved: " + req);
                    } else {
                        req.setStatus("Rejected");
                        System.out.println("Rejected: " + req);

                    }}
            }
        }}
}

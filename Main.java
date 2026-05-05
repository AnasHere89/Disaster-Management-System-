package semproject;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Admin admin = new Admin();
    static QueueUserManagement queueUserManagement = new QueueUserManagement();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Disaster Management System ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");

            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (option) {
                case 1 -> loginMenu();
                case 2 -> registerMenu();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");}
        }}

    private static void loginMenu() {
        System.out.println("\nLogin as:");
        System.out.println("1. Admin");
        System.out.println("2. Volunteer");
        System.out.println("3. Victim");
        System.out.println("0. Back");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1 -> adminLogin();
            case 2 -> volunteerLogin();
            case 3 -> victimLogin();
            case 0 -> System.out.println("Going back...");
            default -> System.out.println("Invalid option. Please try again.");}
    }

    private static void adminLogin() {
        System.out.println("\nEnter Admin Username:");
        String username = scanner.nextLine();
        System.out.println("Enter Admin Password:");
        String password = scanner.nextLine();

        if (admin.login(username, password)) {
            adminMenu();
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void volunteerLogin() {
        System.out.println("\nEnter Volunteer Name:");
        String name = scanner.nextLine();
        Volunteer volunteer = queueUserManagement.getVolunteer(name);
        if (volunteer != null) {
            volunteerMenu(volunteer);
        } else {
            System.out.println("Volunteer not found.");
        }
    }

    private static void victimLogin() {
        System.out.println("\nEnter Victim Name:");
        String name = scanner.nextLine();
        Victim victim = queueUserManagement.getVictim(name);
        if (victim != null) {
            victimMenu(victim);
        } else {
            System.out.println("Victim not found.");
        }
    }

    private static void registerMenu() {
        System.out.println("\nRegister as:");
        System.out.println("1. Volunteer");
        System.out.println("2. Victim");
        System.out.println("0. Back");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1 -> registerVolunteer();
            case 2 -> registerVictim();
            case 0 -> System.out.println("Going back...");
            default -> System.out.println("Invalid option. Please try again.");
        }
    }

    private static void registerVolunteer() {
        System.out.println("\nEnter Volunteer Name:");
        String name = scanner.nextLine();
        System.out.println("Enter Volunteer Location :");
        String location = scanner.nextLine();

        Volunteer volunteer = new Volunteer(name, location);
        queueUserManagement.addVolunteer(volunteer);
        System.out.println("Volunteer registered successfully.");
    }

    private static void registerVictim() {
        System.out.println("\nEnter Victim Name:");
        String name = scanner.nextLine();
        System.out.println("Enter Victim Location:");
        String location = scanner.nextLine();

        Victim victim = new Victim(name, location);
        queueUserManagement.addVictim(victim);
        System.out.println("Victim registered successfully.");
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View Volunteers");
            System.out.println("2. View Victims");
            System.out.println("3. Assign Task to Volunteer");
            System.out.println("4. View Disaster Reports");
            System.out.println("5. Add Resources");
            System.out.println("6. View Inventory");
            System.out.println("7. View & Approve Resource Requests");
            System.out.println("0. Logout");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> admin.viewVolunteers();
                case 2 -> admin.viewVictims();
                case 3 -> admin.assignReportToVolunteer();
                case 4 -> admin.viewDisasterReports();
                case 5 -> admin.addResources();
                case 6 -> admin.viewInventory();
                case 7 -> admin.processResourceRequests();
                case 0 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void volunteerMenu(Volunteer volunteer) {
        System.out.println("\nWelcome, " + volunteer.getName());
        while (true) {
            System.out.println("\n--- Volunteer Menu ---");
            System.out.println("1. View Assigned Reports");
            System.out.println("2. Accept or Reject Reports");
            System.out.println("3.Get Shortest distance to Victim City" +
                    "");
            System.out.println("0. Logout");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> volunteer.viewAssignedReports();
                case 2 -> admin.handleVolunteerResponse(volunteer);
                case 3-> volunteer.getShortestDistance();
                case 0 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void victimMenu(Victim victim) {
        System.out.println("\nWelcome, " + victim.getName());
        while (true) {
            System.out.println("\n--- Victim Menu ---");
            System.out.println("1. File a Report");
            System.out.println("2. Request a Resource");
            System.out.println("0. Logout");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> admin.recieveReports(victim.fileReport());
                case 2 -> victim.requestResource();
                case 0 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
}

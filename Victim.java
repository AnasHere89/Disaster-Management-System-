package semproject;

import java.util.ArrayList;
import java.util.Scanner;

public class Victim {
    private String name;
    private String location;

    // List to store requests made by this victim
    public ArrayList<ResourceRequest> requests = new ArrayList<>();

    public Victim(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public DisasterReport fileReport() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter disaster type: ");
        String type = sc.nextLine();
        System.out.println("Enter location : ");
        String location = sc.nextLine();
        System.out.println("Enter severity: ");
        String severity = sc.nextLine();
        return DisasterReport.fileReport(type, location, severity);
    }

    public void requestResource() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter resource type (e.g., Medicine, Tent): ");
        String type = sc.nextLine();
        System.out.println("Enter resource name: ");
        String name = sc.nextLine();
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter priority (High / Medium / Low): ");
        String priority = sc.nextLine();

        ResourceRequest req = new ResourceRequest(type, name, quantity, priority);
        QueueUserManagement.resourceRequestQueue.add(req);
        System.out.println("Request submitted: " + req);
    }


    public  ArrayList<ResourceRequest> getRequests() {
        return requests;
    }

    @Override
    public String toString() {
        return "Victim: " + name + " (Location: " + location + ")";
    }
}

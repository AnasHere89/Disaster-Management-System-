package semproject;

import java.util.Scanner;

class Volunteer {
    private String name;
    private String location;
    CustomQueue<DisasterReport> assignedReports = new CustomQueue<>();

    public Volunteer(String name, String location) {
        this.name = name;
        this.location = location;
    }
    public void getShortestDistance(){
        Graph g = new Graph();
        g.createGraph();
        Scanner sc=new Scanner(System.in);
        String source=getLocation();
        System.out.println("Enter your destination city(Victim City): ");
        String destination = sc.nextLine();
        int shortestDistance = g.getShortestDistance(source, destination);
        System.out.println("Shortest distance from "+source+" to "+destination+": " + shortestDistance + " km");
    }


    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public void viewAssignedReports() {
        if (assignedReports.isEmpty()) {
            System.out.println(name + " has no reports assigned.");
            return;
        }

        int count = 1;
        for (DisasterReport report : assignedReports.getAll()) {
            System.out.println(count + ". " + report);
            count++;
        }
    }

    public void acceptOrRejectReport(int reportIndex, boolean accept) {
        if (reportIndex < 1 || reportIndex > assignedReports.size()) {
            System.out.println("Invalid report index.");
            return;
        }

        DisasterReport report = assignedReports.getAll().get(reportIndex - 1);
        if (accept) {
            report.updateStatus("Accepted");
            System.out.println(name + " accepted the report.");
        } else {
            report.updateStatus("Rejected");
            System.out.println(name + " rejected the report.");
        }
    }

    public void assignReport(DisasterReport report) {
        assignedReports.enqueue(report);
    }

    @Override
    public String toString() {
        return "Volunteer: " + name + " (Location : " + location + ")";
    }
}

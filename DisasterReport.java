package semproject;

class DisasterReport {
    private String type;
    private String location;
    private String severity;
    private String status = "Pending";

    public DisasterReport(String type, String location, String severity) {
        this.type = type;
        this.location = location;
        this.severity = severity;
    }

    public String getLocation() {
        return location;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public String getType() {
        return type;
    }

    public String getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return "Disaster Report: " + type + " at Location " + location + " with Severity " + severity + " (Status: " + status + ")";
    }


    public static DisasterReport fileReport(String type, String location, String severity) {
        return new DisasterReport(type, location, severity);
    }
}

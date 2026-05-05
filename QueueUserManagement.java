package semproject;

import java.util.ArrayList;
import java.util.List;

class QueueUserManagement {
    public static CustomQueue<Volunteer> volunteerQueue = new CustomQueue<>();
    public static CustomQueue<Victim> victimQueue = new CustomQueue<>();
    public static CustomQueue<DisasterReport> reports = new CustomQueue<>();
    public static CustomLinkedList<ResourceRequest> resourceRequestQueue = new CustomLinkedList<>();



    public static void addVolunteer(Volunteer volunteer) {
        volunteerQueue.enqueue(volunteer);
    }

    public static void addVictim(Victim victim) {
        victimQueue.enqueue(victim);
    }

    public static Volunteer getVolunteer(String name) {
        for (Volunteer volunteer : volunteerQueue.getAll()) {
            if (volunteer.getName().equals(name)) {
                return volunteer;
            }
        }
        return null;
    }

    public static Victim getVictim(String name) {
        for (Victim victim : victimQueue.getAll()) {
            if (victim.getName().equals(name)) {
                return victim;
            }
        }
        return null;
    }
}

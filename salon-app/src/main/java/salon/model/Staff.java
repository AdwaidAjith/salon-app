package salon.model;

import java.util.ArrayList;
import java.util.List;

public class Staff extends Person {

    private String specialization;
    private String availability; 

    private final List<Integer> assignedServiceIds;
    private final List<Integer> scheduleAppointmentIds;
    
    public Staff() {
        this.assignedServiceIds = new ArrayList<>();
        this.scheduleAppointmentIds = new ArrayList<>();
        this.availability = "AVAILABLE";
    }

    public Staff(int id, String name, long phoneNumber,
                 String specialization, String availability) {
        super(id, name, phoneNumber);
        this.specialization = specialization;
        this.availability = availability;
        this.assignedServiceIds = new ArrayList<>();
        this.scheduleAppointmentIds = new ArrayList<>();
    }

    public void assignService(int serviceId) {
        if (!assignedServiceIds.contains(serviceId)) {
            assignedServiceIds.add(serviceId);
            System.out.println("Service ID " + serviceId + " assigned to " + getName() + ".");
        }
    }

    public void updateAvailability(String newAvailability) {
        this.availability = newAvailability;
        System.out.println(getName() + "'s availability updated to: " + availability);
    }

    public void acceptAppointment(Appointment appointment) {
        if (appointment == null) return;
        
        appointment.setStaffId(this.id); 
        appointment.confirmAppointment();
        scheduleAppointmentIds.add(appointment.getAppointmentId());
        this.availability = "BUSY";
    }

    public void completeService(Appointment appointment) {
        if (appointment == null) return;
        
        appointment.completeAppointment();
        scheduleAppointmentIds.remove(Integer.valueOf(appointment.getAppointmentId()));
        this.availability = "AVAILABLE";
    }

    @Override
    public void displayInfo() {
        System.out.println("------ Staff Info ------");
        System.out.println("ID             : " + id);
        System.out.println("Name           : " + name);
        System.out.println("Specialization : " + specialization);
        System.out.println("Availability   : " + availability);
    }

    public int getStaffId() { return id; }
    public String getStaffName() { return name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String spec) { this.specialization = spec; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public List<Integer> getAssignedServiceIds() { return assignedServiceIds; }

    @Override
    public String toString() {
        return name + " (" + specialization + ")";
    }
}
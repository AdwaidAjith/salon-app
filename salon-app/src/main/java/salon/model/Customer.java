package salon.model;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {

    private String gender;
    private final List<Integer> appointmentIds;

    public Customer() {
        this.appointmentIds = new ArrayList<>();
    }

    public Customer(int id, String name, long phoneNumber, String gender) {
        super(id, name, phoneNumber); 
        this.gender = gender;
        this.appointmentIds = new ArrayList<>();
    }

    public void viewServices(List<Service> services) {
        if (services == null || services.isEmpty()) {
            System.out.println("No services currently available.");
            return;
        }
        System.out.println("\n===== Available Services =====");
        for (Service s : services) {
            s.displayService();
        }
    }

    public Appointment bookAppointment(int appointmentId, String date, String time, int serviceId) {
        Appointment appt = new Appointment(appointmentId, date, serviceId, time, this.id);
        appt.createAppointment();
        appointmentIds.add(appointmentId);
        System.out.println("Appointment booked successfully! ID: " + appointmentId);
        return appt;
    }

    public void cancelAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }
        appointment.cancelAppointment();
        appointmentIds.remove(Integer.valueOf(appointment.getAppointmentId()));
        System.out.println("Appointment ID " + appointment.getAppointmentId() + " cancelled.");
    }

    public void viewAppointments(List<Appointment> appointments) {
        System.out.println("\n===== Appointments for " + getName() + " =====");
        boolean found = false;
        for (Appointment a : appointments) {
            if (a.getCustomerId() == this.id) {
                a.viewAppointment();
                found = true;
            }
        }
        if (!found) System.out.println("No appointments found.");
    }

    @Override
    public void displayInfo() {
        System.out.println("------ Customer Info ------");
        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Phone   : " + phoneNumber);
        System.out.println("Gender  : " + gender);
    }

    public int getCustomerId() { return id; }
    public void setCustomerId(int id) { this.id = id; }

    public String getCustomerName() { return name; }
    public void setCustomerName(String name) { this.name = name; }

    public long getCustomerNumber() { return phoneNumber; }
    public void setCustomerNumber(long phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public List<Integer> getAppointmentIds() { return appointmentIds; }

    @Override
    public String toString() {
        return "Customer{id=" + id
                + ", name='" + name + "'"
                + ", phone=" + phoneNumber
                + ", gender='" + gender + "'}";
    }
}
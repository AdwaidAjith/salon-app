package salon.model;

public class Appointment {

    public static final String STATUS_PENDING   = "PENDING";
    public static final String STATUS_CONFIRMED = "CONFIRMED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_COMPLETED = "COMPLETED";

    private int    appointmentId;
    private String appointmentDate;
    private int    serviceId;
    private String appointmentTime;
    private int    customerId;
    private String status;
    private int    staffId;

    public Appointment() {
        this.status = STATUS_PENDING;
    }

    public Appointment(int appointmentId, String appointmentDate,
                       int serviceId, String appointmentTime,
                       int customerId) {
        this.appointmentId   = appointmentId;
        this.appointmentDate = appointmentDate;
        this.serviceId       = serviceId;
        this.appointmentTime = appointmentTime;
        this.customerId      = customerId;
        this.status          = STATUS_PENDING;
    }

    public void createAppointment() {
        this.status = STATUS_PENDING;
        System.out.println("Appointment created: ID=" + appointmentId
                + " on " + appointmentDate + " at " + appointmentTime
                + " | Status: " + status);
    }

    public void cancelAppointment() {
        if (STATUS_CANCELLED.equals(this.status)) {
            System.out.println("Appointment ID " + appointmentId + " is already cancelled.");
            return;
        }
        this.status = STATUS_CANCELLED;
        System.out.println("Appointment ID " + appointmentId + " has been cancelled.");
    }

    public void updateAppointment(String newDate, String newTime, int newServiceId) {
        if (STATUS_CANCELLED.equals(this.status) || STATUS_COMPLETED.equals(this.status)) {
            System.out.println("Cannot update a " + status + " appointment.");
            return;
        }
        if (newDate != null && !newDate.isEmpty())  this.appointmentDate = newDate;
        if (newTime != null && !newTime.isEmpty())  this.appointmentTime = newTime;
        if (newServiceId > 0)                       this.serviceId       = newServiceId;
        System.out.println("Appointment ID " + appointmentId + " updated successfully.");
    }

    public void viewAppointment() {
        System.out.println("------ Appointment ------");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Date           : " + appointmentDate);
        System.out.println("Time           : " + appointmentTime);
        System.out.println("Service ID     : " + serviceId);
        System.out.println("Customer ID    : " + customerId);
        System.out.println("Staff ID       : " + (staffId == 0 ? "Not assigned" : staffId));
        System.out.println("Status         : " + status);
    }

    public void confirmAppointment() {
        this.status = STATUS_CONFIRMED;
        System.out.println("Appointment ID " + appointmentId + " confirmed.");
    }

    public void completeAppointment() {
        this.status = STATUS_COMPLETED;
        System.out.println("Appointment ID " + appointmentId + " marked as completed.");
    }

    public String getDate() { return appointmentDate; }
    public String getTime() { return appointmentTime; }

    public int    getAppointmentId()                 { return appointmentId; }
    public void   setAppointmentId(int id)           { this.appointmentId = id; }

    public String getAppointmentDate()               { return appointmentDate; }
    public void   setAppointmentDate(String date)    { this.appointmentDate = date; }

    public int    getServiceId()                     { return serviceId; }
    public void   setServiceId(int serviceId)        { this.serviceId = serviceId; }

    public String getAppointmentTime()               { return appointmentTime; }
    public void   setAppointmentTime(String time)    { this.appointmentTime = time; }

    public int    getCustomerId()                    { return customerId; }
    public void   setCustomerId(int customerId)      { this.customerId = customerId; }

    public String getStatus()                        { return status; }
    public void   setStatus(String status)           { this.status = status; }

    public int    getStaffId()                       { return staffId; }
    public void   setStaffId(int staffId)            { this.staffId = staffId; }

    @Override
    public String toString() {
        return "Appointment{id=" + appointmentId
                + ", date='" + appointmentDate + "'"
                + ", time='" + appointmentTime + "'"
                + ", serviceId=" + serviceId
                + ", customerId=" + customerId
                + ", status='" + status + "'}";
    }
}
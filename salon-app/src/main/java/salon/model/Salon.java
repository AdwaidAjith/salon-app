package salon.model;

import java.util.ArrayList;
import java.util.List;

public class Salon {

    private String salonLocation;
    private int    salonOpening;
    private int    salonClosing;
    private long   salonContactNumber;

    private List<Staff>       staffList;
    private List<Service>     serviceList;
    private List<Appointment> appointmentList;
    private List<Customer>    customerList;

    public Salon() {
        this.staffList       = new ArrayList<>();
        this.serviceList     = new ArrayList<>();
        this.appointmentList = new ArrayList<>();
        this.customerList    = new ArrayList<>();
    }

    public Salon(String salonLocation, int salonOpening,
                 int salonClosing, long salonContactNumber) {
        this();
        this.salonLocation      = salonLocation;
        this.salonOpening       = salonOpening;
        this.salonClosing       = salonClosing;
        this.salonContactNumber = salonContactNumber;
    }

    public String getSalonLocation()      { return salonLocation; }
    public int    getSalonOpening()       { return salonOpening; }
    public int    getSalonClosing()       { return salonClosing; }
    public long   getSalonContactNumber() { return salonContactNumber; }

    public void setSalonLocation(String location) {
        this.salonLocation = location;
        System.out.println("Salon location updated to: " + location);
    }

    public void setSalonOpening(int opening) {
        if (opening < 0 || opening > 23) {
            System.out.println("Invalid opening hour. Must be 0-23.");
            return;
        }
        this.salonOpening = opening;
        System.out.println("Salon opening hour set to: " + opening + ":00");
    }

    public void setSalonClosing(int closing) {
        if (closing < 0 || closing > 23) {
            System.out.println("Invalid closing hour. Must be 0-23.");
            return;
        }
        this.salonClosing = closing;
        System.out.println("Salon closing hour set to: " + closing + ":00");
    }

    public void setSalonContactNumber(long contact) {
        this.salonContactNumber = contact;
        System.out.println("Salon contact number updated to: " + contact);
    }

    public void displaySalonDetails() {
        System.out.println("=============================");
        System.out.println("       SALON DETAILS         ");
        System.out.println("=============================");
        System.out.println("Location  : " + salonLocation);
        System.out.println("Opening   : " + salonOpening  + ":00");
        System.out.println("Closing   : " + salonClosing  + ":00");
        System.out.println("Contact   : " + salonContactNumber);
        System.out.println("Staff     : " + staffList.size()   + " member(s)");
        System.out.println("Services  : " + serviceList.size() + " available");
        System.out.println("=============================");
    }

    public void addStaff(Staff staff) {
        staffList.add(staff);
        System.out.println("Staff added: " + staff.getStaffName());
    }

    public void removeStaff(int staffId) {
        staffList.removeIf(s -> s.getStaffId() == staffId);
        System.out.println("Staff ID " + staffId + " removed.");
    }

    public void addService(Service service) {
        serviceList.add(service);
        System.out.println("Service added: " + service.getServiceName());
    }

    public void removeService(int serviceId) {
        serviceList.removeIf(s -> s.getServiceId() == serviceId);
        System.out.println("Service ID " + serviceId + " removed.");
    }

    public void addAppointment(Appointment appointment) {
        appointmentList.add(appointment);
    }

    public void registerCustomer(Customer customer) {
        customerList.add(customer);
        System.out.println("Customer registered: " + customer.getCustomerName());
    }

    public Staff findStaffById(int id) {
        return staffList.stream().filter(s -> s.getStaffId() == id).findFirst().orElse(null);
    }

    public Service findServiceById(int id) {
        return serviceList.stream().filter(s -> s.getServiceId() == id).findFirst().orElse(null);
    }

    public Appointment findAppointmentById(int id) {
        return appointmentList.stream()
                .filter(a -> a.getAppointmentId() == id).findFirst().orElse(null);
    }

    public Customer findCustomerById(int id) {
        return customerList.stream()
                .filter(c -> c.getCustomerId() == id).findFirst().orElse(null);
    }

    public List<Staff>       getStaffList()       { return staffList; }
    public List<Service>     getServiceList()     { return serviceList; }
    public List<Appointment> getAppointmentList() { return appointmentList; }
    public List<Customer>    getCustomerList()    { return customerList; }

    @Override
    public String toString() {
        return "Salon{location='" + salonLocation
                + "', hours=" + salonOpening + ":00-" + salonClosing + ":00"
                + ", contact=" + salonContactNumber + "}";
    }
}
package salon.manager;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import salon.model.Appointment;
import salon.model.Customer;
import salon.model.Salon;
import salon.model.Service;
import salon.model.Staff;

public class SalonManager {

    private final Salon salon;
    private final FileManager customerFile;
    private final FileManager appointmentFile;
    private final FileManager serviceFile;
    private final FileManager staffFile;

    private final AtomicInteger nextCustomerId    = new AtomicInteger(1);
    private final AtomicInteger nextAppointmentId = new AtomicInteger(1);
    private final AtomicInteger nextServiceId     = new AtomicInteger(1);
    private final AtomicInteger nextStaffId       = new AtomicInteger(1);

    public SalonManager(Salon salon) {
        this.salon           = salon;
        this.customerFile    = FileManager.forCustomers();
        this.appointmentFile = FileManager.forAppointments();
        this.serviceFile     = FileManager.forServices();
        this.staffFile       = FileManager.forStaff();
    }

    public boolean isSlotAvailable(String date, String time) {
        return salon.getAppointmentList().stream()
                .noneMatch(a -> a.getDate() != null && 
                                a.getTime() != null && 
                                a.getDate().equals(date) && 
                                a.getTime().equals(time));
    }

    public Appointment processFullBooking(String name, long phone, int serviceId, String date, String time) {
        int cId = nextCustomerId.getAndIncrement();
        Customer customer = new Customer(cId, name, phone, "Not Specified");
        salon.registerCustomer(customer);
        customerFile.writeData(cId + "," + name + "," + phone + ",Not Specified");

        int aId = nextAppointmentId.getAndIncrement();
        Appointment appt = new Appointment(aId, date, serviceId, time, cId);
        salon.addAppointment(appt);
        appointmentFile.writeData(aId + "," + date + "," + time + "," + serviceId + "," + cId + ",PENDING");

        return appt;
    }

    public void assignStaffToAppointment(int appointmentId, int staffId) {
        Appointment appt = salon.findAppointmentById(appointmentId);
        Staff staff = salon.findStaffById(staffId);
        if (appt != null && staff != null) staff.acceptAppointment(appt);
    }

    public Service addService(String name, int price, int duration, String desc) {
        int id = nextServiceId.getAndIncrement();
        Service s = new Service(id, name, price, duration, desc);
        salon.addService(s);
        serviceFile.writeData(id + "," + name + "," + price + "," + duration + "," + desc);
        return s;
    }

    public Staff addStaff(String name, long phone, String spec) {
        int id = nextStaffId.getAndIncrement();
        Staff s = new Staff(id, name, phone, spec, "AVAILABLE");
        salon.addStaff(s);
        staffFile.writeData(id + "," + name + "," + phone + "," + spec);
        return s;
    }

    public List<Customer> getAllCustomers() { return salon.getCustomerList(); }
    public List<Service> getAllServices() { return salon.getServiceList(); }
    public List<Staff> getAllStaff() { return salon.getStaffList(); }
    public List<Appointment> getAllAppointments() { return salon.getAppointmentList(); }
    public Service findService(int id) { return salon.findServiceById(id); }
    public Staff findStaff(int id) { return salon.findStaffById(id); }
    public Salon getSalon() { return salon; }
}
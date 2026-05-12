package salon.ui;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import salon.model.Appointment;
import salon.model.Service;
import salon.model.Staff;

public class SecondaryController {

    @FXML
    private ListView<String> customerList;

    @FXML
    public void initialize() {
        customerList.getItems().clear();
        List<Appointment> allAppointments = SalonApp.getManager().getAllAppointments();

        SalonApp.getManager().getAllCustomers().forEach(customer -> {
            
            
            Appointment appt = allAppointments.stream()
                    .filter(a -> a.getCustomerId() == customer.getCustomerId())
                    .findFirst()
                    .orElse(null);

            String detailLine;
            if (appt != null) {
                Service s = SalonApp.getManager().findService(appt.getServiceId());
                Staff staff = SalonApp.getManager().findStaff(appt.getStaffId()); // NEW: Staff Lookup
                
                String serviceName = (s != null) ? s.getServiceName() : "Unknown";
                String staffName = (staff != null) ? staff.getStaffName() : "Unassigned";
                
               
                detailLine = String.format("%-15s | %-15s | Stylist: %-10s | %s @ %s", 
                    customer.getCustomerName(), 
                    serviceName, 
                    staffName,
                    appt.getDate(), 
                    appt.getTime());
            } else {
                detailLine = String.format("%-15s | No Appointment Found", customer.getCustomerName());
            }

            customerList.getItems().add(detailLine);
        });
    }

    @FXML
    private void switchToPrimary() throws IOException {
        SalonApp.setRoot("primary");
    }
}
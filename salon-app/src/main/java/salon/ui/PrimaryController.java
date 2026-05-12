package salon.ui;

import java.io.IOException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import salon.model.Appointment;
import salon.model.Service;
import salon.model.Staff;

public class PrimaryController {

    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private ComboBox<Service> serviceBox;
    @FXML private ComboBox<Staff> staffBox; 
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> timeBox;

    @FXML
    public void initialize() {
        serviceBox.getItems().setAll(SalonApp.getManager().getAllServices());
        staffBox.getItems().setAll(SalonApp.getManager().getAllStaff());

        timeBox.getItems().setAll(
            "09:00 AM", "10:00 AM", "11:00 AM", 
            "12:00 PM", "01:00 PM", "02:00 PM", 
            "03:00 PM", "04:00 PM", "05:00 PM"
        );
    }

    @FXML
    private void handleBookAppointment() {
        String name = nameField.getText();
        String phoneStr = phoneField.getText();
        Service selectedService = serviceBox.getValue();
        Staff selectedStaff = staffBox.getValue();
        LocalDate date = datePicker.getValue();
        String time = timeBox.getValue();

        if (name != null && !name.isEmpty() && phoneStr != null && !phoneStr.isEmpty() &&
            selectedService != null && selectedStaff != null && date != null && time != null) {
            
            try {
                long phone = Long.parseLong(phoneStr);
                String dateStr = date.toString();

                if (SalonApp.getManager().isSlotAvailable(dateStr, time)) {
                    Appointment appt = SalonApp.getManager().processFullBooking(
                        name, phone, selectedService.getServiceId(), dateStr, time
                    );

                    if (appt != null) {
                        SalonApp.getManager().assignStaffToAppointment(appt.getAppointmentId(), selectedStaff.getStaffId());
                        showAlert(AlertType.INFORMATION, "Booking Success", "Appointment confirmed for " + name);
                        clearForm();
                    }
                } else {
                    showAlert(AlertType.ERROR, "Slot Unavailable", "This time slot is already booked.");
                }
            } catch (NumberFormatException e) {
                showAlert(AlertType.ERROR, "Input Error", "Please enter a valid phone number.");
            }
        } else {
            showAlert(AlertType.WARNING, "Missing Info", "Please fill in all fields.");
        }
    }

    private void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearForm() {
        nameField.clear();
        phoneField.clear();
        serviceBox.setValue(null);
        staffBox.setValue(null);
        datePicker.setValue(null);
        timeBox.setValue(null);
    }

    @FXML
    private void switchToSecondary() throws IOException {
        SalonApp.setRoot("secondary");
    }
}
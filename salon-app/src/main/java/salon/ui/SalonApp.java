package salon.ui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import salon.manager.SalonManager;
import salon.model.Salon;

public class SalonApp extends Application {

    private static Scene scene;
    private static SalonManager manager;

    @Override
    public void init() {
        Salon salon = new Salon("MG Road, Kochi", 9, 20, 9876543210L);
        manager = new SalonManager(salon);
        
        manager.addService("Haircut & Style", 500, 30, "Standard haircut and blow-dry");
        manager.addService("Hair Coloring", 1500, 90, "Global hair coloring");
        manager.addService("Bridal Makeup", 5000, 180, "Full bridal package");
        manager.addService("Manicure", 400, 45, "Nail shaping and polish");

        
        manager.addStaff("Rahul", 9447566811L, "Hair Stylist");
        manager.addStaff("Anjali", 9846055122L, "Makeup Artist");
        manager.addStaff("Suresh", 9072112233L, "General Specialist");

    
    }

    public static SalonManager getManager() {
        return manager;
    }

    @Override
    public void start(Stage stage) throws IOException {
      
        scene = new Scene(loadFXML("primary"), 850, 550);
        stage.setTitle("Salon Management System - " + manager.getSalon().getSalonLocation());
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SalonApp.class.getResource("/com/salon/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
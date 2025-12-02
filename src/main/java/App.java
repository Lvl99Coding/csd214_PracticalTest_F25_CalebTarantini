import com.test.entities.CarEntity;
import com.test.entities.MotorcycleEntity;
import com.test.entities.VehicleEntity;
import services.VehicleService;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private final String menu = "\n***********************\n"
            + " 1. Add Vehicles\n"
            + " 2. Edit Vehicles\n"
            + " 3. Delete Vehicles\n"
            + " 4. List Vehicles\n"
            + "99. Quit\n"
            + "***********************\n"
            + "Enter choice: ";



    private final Scanner input;
    private final PrintStream out;
    private final VehicleService vehicleService;

    public App(InputStream in, PrintStream out, VehicleService vehicleService) {
        this.input = new Scanner(in);
        this.out = out;
        this.vehicleService = vehicleService;
    }

    public void run() {
        while (true) {
            out.print(menu);
            String choiceStr = input.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    editVehicle();
                    break;
                case 3:
                    deleteItem();
                    break;
                case 4:
                    listAny();
                    break;
                case 99:
                    out.println("Exiting application. Goodbye!");
                    return; // Exit the run method
                default:
                    out.println("Invalid choice, please try again.");
            }
        }
    }

    public void editVehicle() {
        listAny();
        Scanner input = new Scanner(System.in);
        out.println("Edit Vehicle Id: ");
        String idStr = input.nextLine();
        long id;

        try {
            id = Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            out.println("Invalid input. Please enter a valid Vehicle ID.");
            return;
        }

        Optional<VehicleEntity> vehicleOpt = vehicleService.getVehicleById(id);

        if (vehicleOpt.isPresent()) {
            VehicleEntity vehicleToEdit = vehicleOpt.get();
            if (vehicleToEdit instanceof CarEntity) {
                CarEntity car = (CarEntity) vehicleToEdit;
                car.edit();
                vehicleToEdit = car;
            }else if (vehicleToEdit instanceof MotorcycleEntity) {
                MotorcycleEntity motorcycle = (MotorcycleEntity) vehicleToEdit;
                motorcycle.edit();
                vehicleToEdit = motorcycle;
            }
            vehicleService.saveVehicle(vehicleToEdit);
            out.println("Vehicle "+vehicleToEdit.getId()+" edited successfully.");

        }else{
            out.println("Vehicle not found.");
        }

    }

    public void deleteItem() {
        listAny();
        out.print("Enter Vehicle ID to delete: ");
        String idStr = input.nextLine();
        long id;

        try {
            id = Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            out.println("Invalid input. Please enter a valid Vehicle ID.");
            return;
        }

        Optional<VehicleEntity> vehicleOpt = vehicleService.getVehicleById(id);

        if (vehicleOpt.isPresent()) {
            vehicleService.deleteVehicle(id);
            out.println("Vehicle with ID " + id + " deleted successfully.");
        } else {
            out.println("Vehicle with ID " + id + " not found.");
        }
    }

    public void addVehicle() {
        out.println("Add New Vehicle: ");
        out.println("1. Car");
        out.println("2. Motorcycle");
        out.print("Select vehicle type: ");
        String vehicleChoice = input.nextLine();
        int choice;

        try {
            choice = Integer.parseInt(vehicleChoice);
        } catch (NumberFormatException e) {
            out.println("Invalid input. Please enter a number.");
            return;
        }

        try {
            switch (choice) {
                case 1:
                    addCar();
                    break;

                case 2:
                    addMotorcycle();
                    break;

                default:
                    out.println("Invalid vehicle type selected. Returning to main menu.");

            }
        } catch (Exception e) {
            out.println("Error adding vehicle: " + e.getMessage());
            out.println("Please try again.");
        }
    }

    public void listAny(){
        out.println("All Vehicles:");
        List<VehicleEntity> vehicles = vehicleService.getAllVehicles();

        if (vehicles.isEmpty()) {
            out.println("No vehicles found.");
        }else{
            for (VehicleEntity vehicle : vehicles) {
                out.println(vehicle.toString());
            }
        }
    }

    public void addCar() {
        CarEntity newCar = new CarEntity();
        newCar.initialize();
        vehicleService.saveVehicle(newCar);
    }

    public void addMotorcycle() {
        MotorcycleEntity newMotorcycle = new MotorcycleEntity();
        newMotorcycle.initialize();
    }
}

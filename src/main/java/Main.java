import com.test.entities.VehicleEntity;
import repos.InMemoryVehicleRepository;
import repos.MySQLVehicleRepository;
import repos.Repository;
import services.VehicleService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Which repository?: ");
        System.out.print("1. In-Memory");
        System.out.print("2. MySQL");
        System.out.print("Enter Choice: ");
        String choice = input.nextLine();
        Repository<VehicleEntity> repository = null;

        switch (choice){
            case "1":
                repository = new InMemoryVehicleRepository();
                System.out.println("Using In-Memory repository.");
                break;
            case "2":
                repository = new MySQLVehicleRepository();
                System.out.println("Using MySQL repository.");
                break;
            default:
                System.out.println("Invalid choice. Exiting application.");
                return;

        }

        try{
            VehicleService vehicleService = new VehicleService(repository);
            App app = new App(System.in, System.out, vehicleService);
            app.run();
        } catch (Exception e){
            System.out.println("Error initializing application: " + e.getMessage());
        }
    }
}

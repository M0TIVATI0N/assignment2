import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    public void run() {
        while (true) {
            menu();
            System.out.println("Enter your choice:");

            if (!input.hasNextInt()) {
                System.out.println("Enter a valid number");
                input.nextLine();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    PrintAllVehicles();
                    break;
                case 2:
                    AddNewCar();
                    break;
                case 3:
                    AddNewBus();
                    break;
                case 4:
                    YearlyInsuranceFees();
                    break;
                case 5:
                    olderThan();
                    break;
                case 6:
                    performServiceForAllVehicles();
                    break;
                case 7:
                    System.out.println("Bye");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void menu() {
        System.out.println("\nWelcome!");
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6. Perform service for all vehicles");
        System.out.println("7. Quit");
    }

    public void PrintAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("There are no vehicles in the system");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v.toString());
            }
        }
    }

    public void AddNewCar() {
        System.out.println("Enter the car model:");
        String model = input.nextLine();
        System.out.println("Enter the year:");
        int year = input.nextInt();
        input.nextLine();
        System.out.println("Enter the Price:");
        double basePrice = input.nextDouble();
        input.nextLine();
        System.out.println("Enter the number of doors:");
        int numberOfDoors = input.nextInt();
        input.nextLine();

        vehicles.add(new Car(model, year, basePrice, numberOfDoors));
        System.out.println("Car has been added to the system");
    }

    public void AddNewBus() {
        System.out.println("Enter the bus model:");
        String model = input.nextLine();
        System.out.println("Enter the year:");
        int year = input.nextInt();
        input.nextLine();
        System.out.println("Enter the Price:");
        double basePrice = input.nextDouble();
        input.nextLine();
        System.out.println("Enter the capacity:");
        int passengerCapacity = input.nextInt();
        input.nextLine();

        vehicles.add(new Bus(model, year, basePrice, passengerCapacity));
        System.out.println("Bus has been added to the system");
    }

    public void YearlyInsuranceFees() {
        if (vehicles.isEmpty()) {
            System.out.println("There are no vehicles in the system");
        } else {
            double total = 0;
            for (Vehicle v : vehicles) {
                total += v.calculateInsuranceFee();
            }
            System.out.println("Total yearly insurance fee: " + total);
        }
    }

    public void olderThan() {
        System.out.println("Enter the N (years):");
        int n = input.nextInt();
        input.nextLine();
        boolean found = false;

        for (Vehicle v : vehicles) {
            if (v.getAge(2025) > n) {
                System.out.println(v.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("There is no vehicle older than " + n);
        }
    }

    public void performServiceForAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("Nothing to service");
            return;
        }
        for (Vehicle v : vehicles) {
            if (v instanceof Servicable s) {
                s.performService();
            }
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
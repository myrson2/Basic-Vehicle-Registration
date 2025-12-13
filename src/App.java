import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        Owner owner = null;
        Motorcycle motor = null;
        Car car = null;
        CommercialVehicle commercialVehicle = null;

        ArrayList<Vehicle> vehicleList = new ArrayList<>();

        int choice = 0;
        do {
            System.out.println("\n===== Basic Vehicle Registration =====");
            System.out.println("-----> Car (1)");
            System.out.println("-----> Motorcycle (2)");
            System.out.println("-----> Commercial Vehicle (3)");
            System.out.println("-----> Registered Vehicles (4)");
            System.out.println("-----> Exit (5)\n");

            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            // initialization for vehicle class (superclass)
            String brand, model, fuelType;
            int year, licenseNumber;

            // for Owner Class
            String ownerName, ownerAddress, ownerContact;

            // Subclasses
            // initialization for car class 
            int numOfDoors;
            boolean hasSunroof, isElectric;

            // initialization for motorcycle class
            int engineCapacity;
            boolean hasSidecar, isSportsBike;

            // initialization for Commercial Vehicle 
            int cargoCapacity;
            String businessPermit;

            switch(choice){
                case 1:
                    do{
                        System.out.println("===== Car Registration Form =====");

                        // Personal Information

                        System.out.println("\n**Personal Information **");

                        System.out.print("Owner name: ");
                        ownerName = scan.nextLine();

                        System.out.print("Owner Address: ");
                        ownerAddress = scan.nextLine();

                        System.out.print("Owner Contact #: ");
                        ownerContact = scan.nextLine();

                        owner = new Owner(ownerName, ownerAddress, ownerContact);

                        // Car Information
                        
                        System.out.println("\n**Car Information **");

                        System.out.print("Brand: ");
                        brand = scan.nextLine();
                        
                        System.out.print("Model: ");
                        model = scan.nextLine();
                    
                        System.out.print("Year: ");
                        year = scan.nextInt();
                        scan.nextLine();
                        
                        System.out.print("License Number: ");
                        licenseNumber = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Fuel Type: ");
                        fuelType = scan.nextLine();
                        
                        System.out.print("Number of Doors: ");
                        numOfDoors = scan.nextInt();
                        scan.nextLine();
                        
                        System.out.print("Electric (Y|N): ");
                        isElectric = scan.nextLine().trim().toUpperCase().equals("Y");

                        System.out.print("Has Sunroof (Y|N): ");
                        hasSunroof = scan.nextLine().trim().toUpperCase().equals("Y");

                        car = new Car(brand, model, year, licenseNumber, fuelType, owner, numOfDoors, isElectric, hasSunroof);

                        System.out.println();

                            if(car.validateRegistration()){
                                vehicleList.add(car);   
                                System.out.println("Registration Successful.");
                            } else {
                                System.out.println("Unsuccessfull. Make sure these requirements are satisfied: \n");
                                System.out.println("1. Year must be >= 1990\n2.License number cannot be empty\n3.Contact number must be 11 digits\n");
                            }
                        
                    } while(!car.validateRegistration());

                    break;
                    
                case 2:
                    do{
                        System.out.println("===== Motorcycle Registration Form =====");

                        // Personal Information

                        System.out.println("\n**Personal Information **");

                        System.out.print("Owner name: ");
                        ownerName = scan.nextLine();

                        System.out.print("Owner Address: ");
                        ownerAddress = scan.nextLine();

                        System.out.print("Owner Contact #: ");
                        ownerContact = scan.nextLine();

                        owner = new Owner(ownerName, ownerAddress, ownerContact);

                        // Motorcycle Information

                        System.out.println("\n**Motorcycle Information **");

                        System.out.print("Brand: ");
                        brand = scan.nextLine();
                        
                        System.out.print("Model: ");
                        model = scan.nextLine();
                    
                        System.out.print("Year: ");
                        year = scan.nextInt();
                        scan.nextLine();
                        
                        System.out.print("License Number: ");
                        licenseNumber = scan.nextInt();

                        System.out.print("Fuel Type: ");
                        fuelType = scan.nextLine();

                        System.out.print("Engine Capacity: ");
                        engineCapacity = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Has Sidecar (Y|N): ");
                        hasSidecar = scan.nextLine().trim().toUpperCase().equals("Y");
                        
                        System.out.print("Sport Bike (Y|N): ");
                        isSportsBike = scan.nextLine().trim().toUpperCase().equals("Y");

                        motor = new Motorcycle(brand, model, year, licenseNumber, fuelType, owner, engineCapacity, hasSidecar, isSportsBike);

                        System.out.println();

                                if(motor.validateRegistration()){
                                    vehicleList.add(motor);   
                                    System.out.println("Registration Successful.");
                                } else {
                                    System.out.println("Unsuccessfull. Make sure these requirements are satisfied: \n");
                                    System.out.println("1. Year must be >= 1990\n2.License number cannot be empty\n3.Contact number must be 11 digits\n");
                                }
                                
                    } while(!motor.validateRegistration());

                    break;
                case 3:
                    do{
                        System.out.println("===== Commercial Vehicle Registration Form =====");

                        // Personal Information

                        System.out.println("\n**Personal Information **");

                        System.out.print("Owner name: ");
                        ownerName = scan.nextLine();

                        System.out.print("Owner Address: ");
                        ownerAddress = scan.nextLine();

                        System.out.print("Owner Contact #: ");
                        ownerContact = scan.nextLine();

                        owner = new Owner(ownerName, ownerAddress, ownerContact);

                        // Commercial Vehicle Information

                        System.out.println("\n**Commercial Vehicle Information **");

                        System.out.print("Brand: ");
                        brand = scan.nextLine();
                        
                        System.out.print("Model: ");
                        model = scan.nextLine();
                    
                        System.out.print("Year: ");
                        year = scan.nextInt();
                        scan.nextLine();
                        
                        System.out.print("License Number: ");
                        licenseNumber = scan.nextInt();

                        System.out.print("Fuel Type: ");
                        fuelType = scan.nextLine();

                        System.out.print("Cargo Capacity: ");
                        cargoCapacity = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Business Permit: ");
                        businessPermit = scan.nextLine();

                        commercialVehicle = new CommercialVehicle(brand, model, year, licenseNumber, fuelType, owner, cargoCapacity, businessPermit);

                                if(commercialVehicle.validateRegistration()){
                                    vehicleList.add(commercialVehicle);   
                                    System.out.println("Registration Successful.");
                                } else {
                                    System.out.println("Unsuccessfull. Make sure these requirements are satisfied: \n");
                                    System.out.println("1. Year must be >= 1990\n2.License number cannot be empty\n3.Contact number must be 11 digits\n");
                                }

                    } while(!commercialVehicle.validateRegistration());

                    break;

                case 4:
                    System.out.println("===== Registered Vehicles =====");
                    if(vehicleList.isEmpty()) {
                        System.out.println("#$#$#$#$ No registered Vehicles #$#$#$#$#$");
                        break;
                    } 

                    System.out.println("Type of Vehicle: ");
                    String vehicleType = scan.nextLine().toLowerCase().trim();

                        switch(vehicleType){
                            case "car":
                                for (Vehicle vehicle : vehicleList) {
                                    if(vehicle instanceof Car){
                                        Car c = (Car) vehicle;
                                        
                                        c.displayInfo();
                                        
                                        System.out.println("Inspection Schedule: " + c.determineInspectionSchedule());

                                        if(c.validateRegistration()){
                                            System.out.println("Registration Status: Valid");
                                        } else {
                                            System.out.println("Registration Status: Invalid");
                                        }

                                        System.out.println("Final Registration Fee: " + c.calculateRegistrationFee());
                                    }
                                }
                                break;
                            case "motorcycle":
                                for (Vehicle vehicle : vehicleList) {
                                    if(vehicle instanceof Motorcycle){
                                        Motorcycle m = (Motorcycle) vehicle;
                                        
                                        m.displayInfo();
                                        
                                        System.out.println("Inspection Schedule: " + m.determineInspectionSchedule());

                                        if(m.validateRegistration()){
                                            System.out.println("Registration Status: Valid");
                                        } else {
                                            System.out.println("Registration Status: Invalid");
                                        }

                                        System.out.println("Final Registration Fee: " + m.calculateRegistrationFee());
                                    }
                                }
                                break;
                            case "commercialvehicle":
                                for (Vehicle vehicle : vehicleList) {
                                    if(vehicle instanceof CommercialVehicle){
                                        CommercialVehicle cv = (CommercialVehicle) vehicle;
                                        
                                        cv.displayInfo();
                                        
                                        System.out.println("Inspection Schedule: " + cv.determineInspectionSchedule());

                                        if(cv.validateRegistration()){
                                            System.out.println("Registration Status: Valid");
                                        } else {
                                            System.out.println("Registration Status: Invalid");
                                        }

                                        System.out.println("Final Registration Fee: " + cv.calculateRegistrationFee());
                                    }
                                }
                                break;
                        }

                    break;
                case 5:
                    System.out.println("Exiting....");
                    scan.close();
                    break;
                default:
                    break;
            }
        } while(choice != 5);
        
        System.out.println("Thanks for using the system");
    }
}

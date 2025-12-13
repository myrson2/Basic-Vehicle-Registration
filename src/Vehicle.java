public class Vehicle {
    private String brand;
    private String model;
    private int year;
    private int licenseNumber;
    private String fuelType;
    private Owner owner;

    public Vehicle(String brand, String model, int year, int licenseNumber, String fuelType, Owner owner){
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.licenseNumber = licenseNumber;
        this.fuelType = fuelType;
        this.owner = owner;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getLicenseNumber() {
        return licenseNumber;
    }

    public void displayInfo(){
        System.out.println("===== Personal Information =====\n");
        System.out.println("Name: " + owner.getOwnerName());
        System.out.println("Address: " + owner.getAddress());
        System.out.println("Contact #: " + owner.getContactNumber());

        System.out.println("\n===== Vehicle Information =====\n");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Age: " + calculateVehicleAge());
        System.out.println("License Number: " + licenseNumber);
        System.out.println("Fuel Type: " + fuelType);
        
    }

    public int calculateVehicleAge(){
        return 2025 - year;
    }

    public boolean validateRegistration() {
        return year >= 1990
            && licenseNumber != 0
            && owner.getContactNumber() != null
            && owner.getContactNumber().length() == 11;
    }


    public int calculateRegistrationFee(){
        return 0;
    }

    public String determineInspectionSchedule(){
        return "12 Months";
    }
}

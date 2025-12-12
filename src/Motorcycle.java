public class Motorcycle extends Vehicle {
    private int engineCapacity;
    private boolean hasSidecar;
    private boolean isSportsBike;

    public Motorcycle(String brand, String model, int year, int liscenseNumber, String fuelType, Owner owner,
        int engineCapacity, boolean hasSidecar, boolean isSportsBike
    ){
        super(brand, model, year, liscenseNumber, fuelType, owner);
        this.engineCapacity = engineCapacity;
        this.hasSidecar = hasSidecar;
        this.isSportsBike = isSportsBike;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public boolean hasSidecar(){
        return hasSidecar;
    }

    @Override 
    public double applyDiscount(){
        int currDate = 2025;
        double discount = 0;
        if(currDate - super.getYear() > 10){
            discount = calculateRegistrationFee() * .10; 
        }
        return calculateRegistrationFee() - discount;
    }

     @Override
    public int calculateRegistrationFee(){
        int fee = 60;
            if(engineCapacity > 500) fee += 0;
            if(isSportsBike) fee += 15;
        return fee;
    }

    @Override
    public void displayInfo(){
        System.out.println("\n=== Motorcycle Information ===");
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Has Side Car: " + hasSidecar);
        System.out.println("Sports Bike: " + isSportsBike);
        System.out.println("Registration fee: " + applyDiscount());
        System.out.println();
    }

    @Override
    public String determineInspectionSchedule(){
        return "6 Months";
    }
}

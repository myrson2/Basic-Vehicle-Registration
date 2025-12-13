public class Motorcycle extends Vehicle {
    public final static int sportBikeFee = 15;
    public final static int motorBaseFee = 60;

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
    public int calculateRegistrationFee(){
        int fee = motorBaseFee;
            if(engineCapacity > 500) fee += 20;
            if(isSportsBike) fee += sportBikeFee;
        return fee;
    }

    @Override
    public void displayInfo(){
        System.out.println("\n=== Motorcycle Information ===");
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Has Side Car: " + hasSidecar);
        System.out.println("Sports Bike: " + isSportsBike);
        System.out.println();
    }

    @Override
    public String determineInspectionSchedule(){
        return "6 Months";
    }
}

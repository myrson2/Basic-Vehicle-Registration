public class Car extends Vehicle{
    public final static int baseFeeCar = 100;
    public final static int electricCarBaseFee = 50;
    public final static int sunRoofCharge = 20;

    private int numberOfDoors;
    private boolean isElectric;
    private boolean hasSunroof;

    public Car(String brand, String model, int year, int liscenseNumber, String fuelType, Owner owner, 
        int numberOfDoors, boolean isElectric, boolean hasSunroof
    ){
        super(brand, model, year, liscenseNumber, fuelType, owner);
        this.numberOfDoors = numberOfDoors;
        this.isElectric = isElectric;
        this.hasSunroof = hasSunroof;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public boolean isElectric(){
        return isElectric;
    }


    @Override
    public boolean validateRegistration() {
        return super.validateRegistration();
    }

    @Override
    public String determineInspectionSchedule() {
        return super.determineInspectionSchedule();
    }

    @Override
    public int calculateRegistrationFee(){
        int fee = 0;
        if(isElectric){
            fee = electricCarBaseFee;
        } else {
            fee = baseFeeCar;
        }

        if(hasSunroof) fee += sunRoofCharge;

        return fee;
    }

    @Override
    public void displayInfo(){
        System.out.println("========== Car Information ==========\n");
        super.displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Electric");
        System.out.println("Has Sun Roof: " + hasSunroof);
    }
}

public class CommercialVehicle extends Vehicle{
    public final static int commercialBaseFee = 200;

    private double cargoCapacity;
    private String businessPermit;

    public CommercialVehicle(String brand, String model, int year, int licenseNumber, String fuelType, Owner owner, double cargoCapacity, String businessPermit){
        super(brand, model, year, licenseNumber, fuelType, owner);
        this.cargoCapacity = cargoCapacity;
        this.businessPermit = businessPermit;
    }

    public double getCargoCapacity() {
        return cargoCapacity;
    }

    public String getBusinessPermit() {
        return businessPermit;
    }

    @Override
     public int calculateRegistrationFee(){
        int fee = commercialBaseFee;
        if(cargoCapacity > 1000){
            fee += 50;
        } 

        if(2025 - super.getYear() > 8){
            int tax = 20;
            fee += tax;
        }

        return fee;
    }

    @Override
    public String determineInspectionSchedule(){
        return "4 Months";
    }

    @Override
    public boolean validateRegistration() {
        if(super.validateRegistration() || businessPermit == null) return false;
        return true;
    }
}

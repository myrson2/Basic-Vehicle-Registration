public class CommercialVehicle extends Vehicle{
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
        final int baseFee = 200;
        int total = 0;
        if(cargoCapacity > 1000){
            total = baseFee + 50;
        } 

        if(2025 - super.getYear() > 8){
            int tax = 20;
            total += tax;
        }

        return total;
    }

    @Override
    public String determineInspectionSchedule(){
        return "4 Months";
    }
}

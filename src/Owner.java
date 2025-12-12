public class Owner {
    private String ownerName;
    private String address;
    private String contactNumber;

    public Owner(String ownerName, String address, String contactNumber){
        this.ownerName = ownerName;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}

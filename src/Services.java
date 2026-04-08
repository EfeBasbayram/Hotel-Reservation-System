public abstract class Services implements Calculable
{
    private int customerID;

    abstract String getServiceType();

    abstract double calculateService();

    @Override
    public double getCost() {
        return calculateService();
    }

    public String displayServiceInfo()
    {
        return "Customer ID: "+ getCustomerID() + ", Service Type: " +getServiceType()+ ", Cost: " + calculateService();
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public static void displayMenu()
    {
        System.out.println("Please select one of the extra services from below:");
        System.out.println("1. Laundry Service");
        System.out.println("2. Spa Service");
    }
}


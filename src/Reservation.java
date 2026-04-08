import javax.swing.*;
import java.util.*;
public class Reservation extends Services implements Comparable<Reservation>
{
    Scanner input = new Scanner(System.in);
    private String hotelName,reservationMonth , cityName;
    private int reservationStart,reservationEnd,reservationID;
    private Room type;

    public Reservation() {
        setCityName(JOptionPane.showInputDialog("Enter city:"));
        setHotelName(JOptionPane.showInputDialog("Hotel Name:"));
        String userInput = JOptionPane.showInputDialog("Room Type: ");
        if (userInput.equals("Single")) type = new Single();
        else if (userInput.equals("Double")) type = new Double();
        else if (userInput.equals("Club")) type = new Club();
        else if (userInput.equals("Family")) type = new Family();
        else if (userInput.equals("FamilyWithView")) type = new FamilyWithView();
        else if (userInput.equals("Suite")) type = new Suite();
        setReservationMonth(JOptionPane.showInputDialog("Reservation Month:"));
        setReservationStart(Integer.parseInt(JOptionPane.showInputDialog("Reservation Start:")));
        setReservationEnd(Integer.parseInt(JOptionPane.showInputDialog("Reservation End:")));
        setReservationID(Room.totalNumOfReservations);
        setCustomerID(getReservationID());
        System.out.printf("\nReservation ID: %d is created!\n", reservationID);
    }

    public void  displayInfo()
    {
        System.out.printf("Reservation for a %s room in %s starts on %s %d and ends on %s %d. Reservation has a total cost of $%.0f.\n\n"
                , type.getName(),getHotelName(),getReservationMonth(), getReservationStart(),getReservationMonth(),getReservationEnd(),calculateService());

    }


    @Override
    String getServiceType() {
        return "Room Booking" ;
    }

    @Override
    double calculateService() {
        int totalPrice = (getReservationEnd()-getReservationStart())*(type.getDailyCost());
        if (getReservationMonth().equals("June") || getReservationMonth().equals("July") || getReservationMonth().equals("August")) totalPrice *= 2;
        return totalPrice;
    }

    @Override
    public int compareTo(Reservation reservation) {
        return this.hotelName.compareTo(reservation.hotelName);
    }
    @Override
    public String displayServiceInfo()
    {
        return "Hotel Name " + getHotelName() + ", Customer ID: "+ getCustomerID() + ", Service Type: " +getServiceType()+ ", Cost: " + calculateService();
    }

    public String getHotelName()
    {
        return hotelName;
    }

    public void setHotelName(String hotelName)
    {
        this.hotelName = hotelName;
    }

    public String getReservationMonth()
    {
        return reservationMonth;
    }

    public void setReservationMonth(String reservationMonth)
    {
        this.reservationMonth = reservationMonth;
    }

    public int getReservationStart()
    {
        return reservationStart;
    }

    public void setReservationStart(int reservationStart)
    {
        this.reservationStart = reservationStart;
    }

    public int getReservationEnd()
    {
        return reservationEnd;
    }

    public void setReservationEnd(int reservationEnd)
    {
        this.reservationEnd = reservationEnd;
    }

    public int getReservationID() {
        return reservationID;
    }

    public void setReservationID(int reservationID) {
        this.reservationID = reservationID;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
}

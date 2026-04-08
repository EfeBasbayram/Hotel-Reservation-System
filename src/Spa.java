import javax.swing.*;
import java.util.*;

public class Spa extends Services
{
    Scanner input = new Scanner(System.in);
    private int days;
    private double spaCost = 100;

    Spa()
    {
        String ID = JOptionPane.showInputDialog(null,"Type the reservation ID to credit this service:");
        setCustomerID(Integer.parseInt(ID));
        String days = JOptionPane.showInputDialog(null,"How many days?:");
        setDays(Integer.parseInt(days));
    }

    @Override
    String getServiceType() {
        return "Spa" ;
    }

    @Override
    double calculateService() {
        return getDays()*getSpaCost();
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double getSpaCost() {
        return spaCost;
    }

    public void setSpaCost(double spaCost) {
        this.spaCost = spaCost;
    }
}

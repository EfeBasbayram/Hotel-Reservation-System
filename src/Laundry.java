import javax.swing.*;
import java.util.*;

public class Laundry extends Services {
    private Scanner input = new Scanner(System.in);
    private int clothingPieces;
    private double laundryCost = 20;

    Laundry()
    {
        String ID = JOptionPane.showInputDialog("Type the reservation ID to credit this service:");
        setCustomerID(Integer.parseInt(ID));
        String pieces = JOptionPane.showInputDialog("How many pieces of clothing?:");
        setClothingPieces(Integer.parseInt(pieces));
    }

    @Override
    String getServiceType() {
        return "Laundry";
    }

    @Override
    double calculateService() {
        return getClothingPieces() * getLaundryCost();
    }

    public int getClothingPieces() {
        return clothingPieces;
    }

    public void setClothingPieces(int clothingPieces) {
        this.clothingPieces = clothingPieces;
    }

    public double getLaundryCost() {
        return laundryCost;
    }

    public void setLaundryCost(double laundryCost) {
        this.laundryCost = laundryCost;
    }
}

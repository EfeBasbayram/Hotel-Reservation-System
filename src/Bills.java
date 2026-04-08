import java.util.*;
public class Bills implements Calculable
{
    private String type , month;
    private double amount;
    Scanner input = new Scanner(System.in);

    Bills()
    {
        System.out.println("Type: ");
        setType(input.nextLine());
        while ( true )
        {
            System.out.println("Amount: ");
            try
            {
                setAmount(input.nextDouble());
                break;
            }
            catch (InputMismatchException exception)
            {
                System.err.println("Bill Amount must be a numeric value!");
                input.nextLine();
            }
        }
        input.nextLine();
        System.out.println("Month: ");
        setMonth(input.nextLine());
    }

    @Override
    public double getCost() {
        return getAmount();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

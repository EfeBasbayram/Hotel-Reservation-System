import java.util.*;
public class Employees implements Calculable
{
    private String name, surname;
    private int ID;
    private double monthlyPayment;
    Scanner input = new Scanner(System.in);

    Employees()
    {
        System.out.println("Name: ");
        setName(input.nextLine());
        System.out.println("Surname: ");
        setSurname(input.nextLine());
        System.out.println("ID: ");
        setID(input.nextInt());
        input.nextLine();
        while ( true )
        {
            System.out.println("Monthly payment: ");
            try
            {
                setMonthlyPayment(input.nextDouble());
                break;
            }
            catch (InputMismatchException exception)
            {
                System.err.println("Monthly Payment must be a numeric value!");
                input.nextLine();

            }
        }
        input.nextLine();
    }

    @Override
    public double getCost() {
        return getMonthlyPayment();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }
}

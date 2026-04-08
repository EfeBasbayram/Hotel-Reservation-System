import java.util.Scanner;
public class HotelSystem
{

    int price,personCount,roomId;
    static int count = 0;
    static Scanner input = new Scanner(System.in);
    static HotelSystem[] data = new HotelSystem[5];

    HotelSystem()
    {
        roomId = ++count;
        System.out.print("Person Count: ");
        personCount = input.nextInt();
        System.out.print("Price: ");
        price = input.nextInt();
        System.out.printf("Room #%d created!\n",roomId);
        data[roomId-1] = this;
    }
    int calculatePrice() { return personCount * price; }
    void displayInfo() { System.out.printf("Room #%d has %d people with a price total of $%d.\n",roomId,personCount,calculatePrice()); }
    static void displayMessage()
    {
        System.out.println("1. Create new Standard Room");
        System.out.println("2. Display all room information");
        System.out.println("3. Display the total number rooms");
        System.out.println("0. Exit");
    }
}
public class Room {

    private int dailyCost, roomSize;
    private boolean hasBath;
    private String name;

    static int totalNumOfReservations = 0;

    Room(int dailyCost , int roomSize, boolean hasBath, String name)
    {
        this.dailyCost = dailyCost;
        this.roomSize = roomSize;
        this.hasBath = hasBath;
        this.name = name;
    }

    @Override
    public String toString()
    {
        return "Room Type:  " + getName() + ", Daily Cost: " + getDailyCost() + ", Room Size: " + getRoomSize() + ", Has Bath: " + isHasBath();
    }

    public static void displayRoomInfos()
    {
        System.out.println("ROOM INFOS:\n");
        System.out.println(new Single());
        System.out.println(new Double());
        System.out.println(new Club());
        System.out.println(new Family());
        System.out.println(new FamilyWithView());
        System.out.println(new Suite() + "\n");
        totalNumOfReservations -= 6;
    }

    public int getDailyCost() {
        return dailyCost;
    }


    public int getRoomSize() {
        return roomSize;
    }


    public boolean isHasBath() {
        return hasBath;
    }


    public String getName() {
        return name;
    }

}

public class Club extends Room
{
    public Club()
    {
        super(250, 45, true , "Club");
        Room.totalNumOfReservations++;
    }
}

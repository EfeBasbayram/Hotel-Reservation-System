public class Single extends Room
{
    public Single()
    {
        super(100, 15, false , "Single");
        Room.totalNumOfReservations++;
    }
}

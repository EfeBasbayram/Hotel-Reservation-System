import java.util.Comparator;

public class CostComparator implements Comparator<Services> {
    @Override
    public int compare(Services serviceOne, Services serviceTwo)
    {
        double priceCompare = serviceTwo.getCost() - serviceOne.getCost();

        if (priceCompare > 0)
        {
            return 1;
        }
        else if (priceCompare < 0)
        {
            return -1;
        }
        else
            return 0;
    }
}

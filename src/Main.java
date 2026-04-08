import java.util.*;

public class Main
{
    public static void main (String[] args)

    {
        new TextFrame();
        Scanner input = new Scanner(System.in);
        List<Calculable> calculables = new ArrayList<>();
        int menuChoice , serviceChoice;
        String cityName , monthName;
        while (true)
        {
            try {
                MenuOptions.displayMenu();
                menuChoice = input.nextInt();
                input.nextLine();
                if (menuChoice > MenuOptions.values().length) {
                    throw new IllegalArgumentException("You entered an invalid menu option. Enter again.");
                }
                switch (MenuOptions.values()[menuChoice - 1]) {

                    case CreateNewReservationWithRoomType: //1
                        Room.displayRoomInfos();
                        calculables.add(new Reservation());
                        break;

                    case DisplayAllReservations: //2
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Reservation tempForReservation) tempForReservation.displayInfo();
                        }
                        break;

                    case ListTheReservationsForASpecificCity: //3
                        System.out.println("Type a city name for a reservation search: ");
                        cityName = input.nextLine();
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Reservation tempForReservation) {
                                if (tempForReservation.getHotelName().contains(cityName))
                                    System.out.println(tempForReservation.getHotelName());
                            }
                        }

                        break;

                    case AddExtraServicesToReservation: //4
                        Services.displayMenu();
                        serviceChoice = input.nextInt();
                        input.nextLine();
                        if (serviceChoice == 1) calculables.add(new Laundry());
                        else if (serviceChoice == 2) calculables.add(new Spa());
                        break;


                    case CalculateTotalCostForEachService: //5
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Services tempForServices) {
                                System.out.printf("The cost for the %s service of reservation ID %d: %.2f\n", tempForServices.getServiceType(), tempForServices.getCustomerID(), tempForServices.calculateService());
                            }
                        }
                        break;

                    case DisplayTotalCostOfEveryCustomer: //6
                        double totalCost;
                        int currentID;
                        for (Calculable calculable : calculables) {
                            totalCost = 0;
                            if (calculable instanceof Reservation tempForReservation) {
                                currentID = tempForReservation.getCustomerID();
                                for (Calculable innerCalculable : calculables) {
                                    if (innerCalculable instanceof Services tempForServices && tempForServices.getCustomerID() == currentID)
                                        totalCost += tempForServices.getCost();
                                }
                                System.out.printf("The total cost of all services of the reservation with ID: %d is %.2f\n", tempForReservation.getReservationID(), totalCost);
                            }
                        }
                        break;
                    case AddAnEmployee: // 7
                        calculables.add(new Employees());
                        break;

                    case AddABill: // 8
                        calculables.add(new Bills());
                        break;

                    case GetMonthlyBalance: //9
                        System.out.println("Enter Month: ");
                        monthName = input.nextLine();
                        int serviceID;
                        boolean isInThisMonth;
                        double income = 0, billExpenses = 0, employeeExpenses = 0, endOfTheMonth;
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Services tempForServices) {
                                if (tempForServices instanceof Reservation tempForReservation && tempForReservation.getReservationMonth().compareToIgnoreCase(monthName) == 0) {
                                    income += tempForReservation.getCost();
                                    System.out.printf("For reservation ID: %d, Service type: %s, Service Cost: %.2f\n", tempForReservation.getReservationID(), tempForReservation.getServiceType(), tempForReservation.getCost());
                                } else if (tempForServices instanceof Laundry || tempForServices instanceof Spa) {
                                    isInThisMonth = false;
                                    serviceID = tempForServices.getCustomerID();
                                    for (Calculable innerCalculable : calculables) {
                                        if (innerCalculable instanceof Reservation reservation && reservation.getReservationID() == serviceID && reservation.getReservationMonth().compareToIgnoreCase(monthName) == 0) {
                                            isInThisMonth = true;
                                            break;
                                        }
                                    }
                                    if (isInThisMonth) {
                                        income += tempForServices.getCost();
                                        System.out.printf("For reservation ID: %d, Service type: %s, Service Cost: %.2f\n", tempForServices.getCustomerID(), tempForServices.getServiceType(), tempForServices.getCost());
                                    }
                                }
                            } else if (calculable instanceof Bills tempForBills && tempForBills.getMonth().compareToIgnoreCase(monthName) == 0)
                                billExpenses += tempForBills.getCost();
                            else if (calculable instanceof Employees tempForEmployees)
                                employeeExpenses += tempForEmployees.getCost();
                        }
                        endOfTheMonth = income - (billExpenses + employeeExpenses);
                        System.out.println("Total monthly income: " + income);
                        System.out.println("Total monthly bills due: " + billExpenses);
                        System.out.println("Total monthly employee cost: " + employeeExpenses);
                        System.out.println("End of month balance: " + endOfTheMonth);
                        break;

                    case ListAllServicesSortedBasedOnCost: // 10
                        List<Services> tempServicesList = new ArrayList<>();
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Services tempForServices) tempServicesList.add(tempForServices);
                        }
                        Collections.sort(tempServicesList, new CostComparator());
                        for (Services service : tempServicesList) {
                            System.out.println(service.displayServiceInfo());
                        }
                        break;

                    case ListAllReservationsSortedBasedOnHotelNames: //11
                        List<Reservation> tempReservationList = new ArrayList<>();
                        for (Calculable calculable : calculables) {
                            if (calculable instanceof Reservation tempForReservation)
                                tempReservationList.add(tempForReservation);
                        }
                        Collections.sort(tempReservationList, new CostComparator());
                        for (Reservation reservation : tempReservationList) {
                            System.out.println(reservation.displayServiceInfo());

                        }
                        break;

                    case Exit: //12
                        System.out.println("Exiting, Goodbye!");
                        System.exit(0);
                        break;

                    default:
                        System.err.println("You entered an invalid menu option. Enter again.");

                }
            }
            catch (IllegalArgumentException exception)
            {
                System.err.println(exception.getMessage());
            }
        }
    }
}

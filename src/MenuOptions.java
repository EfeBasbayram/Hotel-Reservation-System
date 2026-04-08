public enum MenuOptions {
    CreateNewReservationWithRoomType("1. Create new Reservation with Room Type"),
    DisplayAllReservations("2. Display all Reservations"),
    ListTheReservationsForASpecificCity("3. List the reservations for a specific city"),
    AddExtraServicesToReservation("4. Add extra services to a reservation"),
    CalculateTotalCostForEachService("5. Calculate total cost for each service"),
    DisplayTotalCostOfEveryCustomer("6. Display the total cost of every customer"),
    AddAnEmployee("7. Add an employee"),
    AddABill("8. Add a bill"),
    GetMonthlyBalance("9. Get monthly balance"),
    ListAllServicesSortedBasedOnCost("10. List all Services sorted based on cost"),
    ListAllReservationsSortedBasedOnHotelNames("11. List all Reservations sorted based on hotel names"),
    Exit("12. Exit");

    private String desc;

    MenuOptions(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    static void displayMenu() {
        System.out.println();
        for (MenuOptions option : MenuOptions.values()) {
            System.out.println(option.getDesc());
        }
    }
}

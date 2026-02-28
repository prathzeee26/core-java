class TableManager {
    public static void seatGuest(String guestName, int tableNumber) {
        System.out.println("TableManager: Seating " + guestName + " at table " + tableNumber);
        Waiter.takeOrder(guestName, "Pasta");
    }
}
public class Restaurant {
    public static void main(String[] args) {
        startService();
    }
    public static void startService() {
        System.out.println("Restaurant service started");
        TableManager.seatGuest("Sonu", 4);
        System.out.println("Restaurant service ended");
    }
}
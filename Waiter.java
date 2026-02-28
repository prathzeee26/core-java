class Waiter {
    public static void takeOrder(String guestName, String dish) {
        System.out.println("Waiter: Taking order for " + guestName);
        System.out.println("Ordered Dish: " + dish);
        OrderSystem.sendToKitchen(dish);
    }
}
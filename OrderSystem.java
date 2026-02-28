class OrderSystem {
    public static void sendToKitchen(String dish) {
        System.out.println("OrderSystem: Sending order to kitchen");
        Kitchen.receiveOrder(dish);
    }
}

class Kitchen {
    public static void receiveOrder(String dish) {
        System.out.println("Kitchen: Order received for " + dish);
        HeadChef.cook(dish);
    }
}
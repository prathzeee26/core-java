class HeadChef {
    public static void cook(String dish) {
        System.out.println("HeadChef: Cooking " + dish);
        RecipeBook.getSteps(dish);
    }
}
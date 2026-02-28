class RecipeBook {
    public static void getSteps(String dish) {
        System.out.println("RecipeBook: Getting steps for " + dish);
        IngredientList.checkStock(dish);
    }
}

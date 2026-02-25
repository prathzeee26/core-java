class Food {

    static String foodName;
    static String foodType;
    static double price;
    static int calories;
    static boolean isVeg;

    public static boolean createFood(String name, String type,
                                     double foodPrice, int foodCalories,
                                     boolean vegType) {

        boolean isFoodCreated = false;

        boolean isNameValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isCaloriesValid = false;

        if (name != null && !name.trim().isEmpty()) {
            System.out.println("Valid Food Name");
            foodName = name;
            isNameValid = true;
        } else {
            System.out.println("Food Name not valid");
        }

        if (type != null && !type.trim().isEmpty()) {
            System.out.println("Valid Food Type");
            foodType = type;
            isTypeValid = true;
        } else {
            System.out.println("Food Type not valid");
        }

        if (foodPrice > 0) {
            System.out.println("Valid Price");
            price = foodPrice;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (foodCalories > 0) {
            System.out.println("Valid Calories");
            calories = foodCalories;
            isCaloriesValid = true;
        } else {
            System.out.println("Calories not valid");
        }

        isVeg = vegType;

        if (isNameValid && isTypeValid && isPriceValid && isCaloriesValid) {
            isFoodCreated = true;
            System.out.println("Food Created Successfully");
        } else {
            System.out.println("Food Creation Failed");
        }

        return isFoodCreated;
    }

    public static void getFoodDetails() {

        System.out.println("FOOD DETAILS ARE:");
        System.out.println("Food Name: " + foodName);
        System.out.println("Food Type: " + foodType);
        System.out.println("Price: " + price);
        System.out.println("Calories: " + calories);
        System.out.println("Is Veg: " + isVeg);
    }
}
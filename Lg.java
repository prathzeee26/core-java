class Lg {

    static String brand;
    static String model;
    static double price;
    static int capacity;
    static String type;
    static int doorCount;
    static int warrantyYears;
    static boolean isInverterCompressor;
    static String color;
    static int starRating;

    public static boolean createRefrigerator(String brandName, String modelName,
                                             double fridgePrice, int fridgeCapacity,
                                             String fridgeType, int numberOfDoors,
                                             int warrantyPeriod, boolean inverterCompressor,
                                             String fridgeColor, int energyStarRating) {

        boolean isRefrigeratorCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isDoorValid = false;
        boolean isWarrantyValid = false;
        boolean isColorValid = false;
        boolean isStarValid = false;

        if (brandName != null && !brandName.trim().isEmpty()) {
            System.out.println("Valid Brand");
            brand = brandName;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (modelName != null && !modelName.trim().isEmpty()) {
            System.out.println("Valid Model");
            model = modelName;
            isModelValid = true;
        } else {
            System.out.println("Model not valid");
        }

        if (fridgePrice > 0) {
            System.out.println("Valid Price");
            price = fridgePrice;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (fridgeCapacity > 0) {
            System.out.println("Valid Capacity");
            capacity = fridgeCapacity;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (fridgeType != null && !fridgeType.trim().isEmpty()) {
            System.out.println("Valid Type");
            type = fridgeType;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (numberOfDoors > 0) {
            System.out.println("Valid Door Count");
            doorCount = numberOfDoors;
            isDoorValid = true;
        } else {
            System.out.println("Door Count not valid");
        }

        if (warrantyPeriod > 0) {
            System.out.println("Valid Warranty");
            warrantyYears = warrantyPeriod;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        isInverterCompressor = inverterCompressor;

        if (fridgeColor != null && !fridgeColor.trim().isEmpty()) {
            System.out.println("Valid Color");
            color = fridgeColor;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (energyStarRating > 0 && energyStarRating <= 5) {
            System.out.println("Valid Star Rating");
            starRating = energyStarRating;
            isStarValid = true;
        } else {
            System.out.println("Star Rating not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid &&
            isCapacityValid && isTypeValid && isDoorValid &&
            isWarrantyValid && isColorValid && isStarValid) {

            isRefrigeratorCreated = true;
            System.out.println("Refrigerator Created Successfully");
        } else {
            System.out.println("Refrigerator Creation Failed");
        }

        return isRefrigeratorCreated;
    }

    public static void getRefrigeratorDetails() {

        System.out.println("REFRIGERATOR DETAILS ARE:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Capacity (Litres): " + capacity);
        System.out.println("Type: " + type);
        System.out.println("Number of Doors: " + doorCount);
        System.out.println("Warranty Years: " + warrantyYears);
        System.out.println("Inverter Compressor: " + isInverterCompressor);
        System.out.println("Color: " + color);
        System.out.println("Energy Star Rating: " + starRating);
    }
}
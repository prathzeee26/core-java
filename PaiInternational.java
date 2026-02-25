class PaiInternational {

    static String brand;
    static String model;
    static double price;
    static int capacity;
    static String type;
    static int warrantyYears;
    static int rpm;
    static String color;
    static boolean isInverterTechnology;
    static int starRating;

    public static boolean createWashingMachine(String brandName, String modelName,
                                               double machinePrice, int machineCapacity,
                                               String machineType, int warrantyPeriod,
                                               int machineRpm, String machineColor,
                                               boolean inverterTech, int energyStarRating) {

        boolean isMachineCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isWarrantyValid = false;
        boolean isRpmValid = false;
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

        if (machinePrice > 0) {
            System.out.println("Valid Price");
            price = machinePrice;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (machineCapacity > 0) {
            System.out.println("Valid Capacity");
            capacity = machineCapacity;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (machineType != null && !machineType.trim().isEmpty()) {
            System.out.println("Valid Type");
            type = machineType;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (warrantyPeriod > 0) {
            System.out.println("Valid Warranty");
            warrantyYears = warrantyPeriod;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (machineRpm > 0) {
            System.out.println("Valid RPM");
            rpm = machineRpm;
            isRpmValid = true;
        } else {
            System.out.println("RPM not valid");
        }

        if (machineColor != null && !machineColor.trim().isEmpty()) {
            System.out.println("Valid Color");
            color = machineColor;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        isInverterTechnology = inverterTech;

        if (energyStarRating > 0 && energyStarRating <= 5) {
            System.out.println("Valid Star Rating");
            starRating = energyStarRating;
            isStarValid = true;
        } else {
            System.out.println("Star Rating not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid &&
            isCapacityValid && isTypeValid && isWarrantyValid &&
            isRpmValid && isColorValid && isStarValid) {

            isMachineCreated = true;
            System.out.println("Washing Machine Created Successfully");
        } else {
            System.out.println("Washing Machine Creation Failed");
        }

        return isMachineCreated;
    }

    public static void getWashingMachineDetails() {

        System.out.println("WASHING MACHINE DETAILS ARE:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Capacity (kg): " + capacity);
        System.out.println("Type: " + type);
        System.out.println("Warranty Years: " + warrantyYears);
        System.out.println("RPM: " + rpm);
        System.out.println("Color: " + color);
        System.out.println("Inverter Technology: " + isInverterTechnology);
        System.out.println("Energy Star Rating: " + starRating);
    }
}
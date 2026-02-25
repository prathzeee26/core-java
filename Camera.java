class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static boolean isDSLR;
    static String color;
    static double weight;
    static int warrantyYears;
    static String lensType;
    static boolean isWifiSupported;

    public static boolean createCamera(String brandName, String modelName, double cameraPrice,
                                       int megaPixelCount, boolean dslrType,
                                       String cameraColor, double cameraWeight,
                                       int warrantyPeriod, String lensName,
                                       boolean wifiSupport) {

        boolean isCameraCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isMPValid = false;
        boolean isColorValid = false;
        boolean isWeightValid = false;
        boolean isWarrantyValid = false;
        boolean isLensValid = false;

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

        if (cameraPrice > 0) {
            System.out.println("Valid Price");
            price = cameraPrice;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (megaPixelCount > 0) {
            System.out.println("Valid Megapixel");
            megapixel = megaPixelCount;
            isMPValid = true;
        } else {
            System.out.println("Megapixel not valid");
        }

        isDSLR = dslrType;

        if (cameraColor != null && !cameraColor.trim().isEmpty()) {
            System.out.println("Valid Color");
            color = cameraColor;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (cameraWeight > 0) {
            System.out.println("Valid Weight");
            weight = cameraWeight;
            isWeightValid = true;
        } else {
            System.out.println("Weight not valid");
        }

        if (warrantyPeriod > 0) {
            System.out.println("Valid Warranty");
            warrantyYears = warrantyPeriod;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (lensName != null && !lensName.trim().isEmpty()) {
            System.out.println("Valid Lens Type");
            lensType = lensName;
            isLensValid = true;
        } else {
            System.out.println("Lens Type not valid");
        }

        isWifiSupported = wifiSupport;

        if (isBrandValid && isModelValid && isPriceValid && isMPValid &&
            isColorValid && isWeightValid && isWarrantyValid && isLensValid) {

            isCameraCreated = true;
            System.out.println("Camera Created Successfully");
        } else {
            System.out.println("Camera Creation Failed");
        }

        return isCameraCreated;
    }

    public static void getCameraDetails() {

        System.out.println("CAMERA DETAILS ARE:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Megapixel: " + megapixel);
        System.out.println("DSLR: " + isDSLR);
        System.out.println("Color: " + color);
        System.out.println("Weight: " + weight);
        System.out.println("Warranty Years: " + warrantyYears);
        System.out.println("Lens Type: " + lensType);
        System.out.println("WiFi Supported: " + isWifiSupported);
    }
}
class Playstore {

    static String appName;
    static String developerName;
    static double appSize;
    static double rating;
    static int downloads;
    static boolean isFree;
    static String category;
    static String version;
    static boolean isAdsSupported;

    public static boolean createApp(String name, String developer, double size,
                                    double appRating, int totalDownloads,
                                    boolean free, String appCategory,
                                    String appVersion, boolean adsSupport) {

        boolean isAppCreated = false;

        boolean isNameValid = false;
        boolean isDeveloperValid = false;
        boolean isSizeValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isCategoryValid = false;
        boolean isVersionValid = false;

        if (name != null && !name.trim().isEmpty()) {
            System.out.println("Valid App Name");
            appName = name;
            isNameValid = true;
        } else {
            System.out.println("App Name not valid");
        }

        if (developer != null && !developer.trim().isEmpty()) {
            System.out.println("Valid Developer Name");
            developerName = developer;
            isDeveloperValid = true;
        } else {
            System.out.println("Developer Name not valid");
        }

        if (size > 0) {
            System.out.println("Valid App Size");
            appSize = size;
            isSizeValid = true;
        } else {
            System.out.println("App Size not valid");
        }

        if (appRating >= 0 && appRating <= 5) {
            System.out.println("Valid Rating");
            rating = appRating;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (totalDownloads > 0) {
            System.out.println("Valid Downloads");
            downloads = totalDownloads;
            isDownloadsValid = true;
        } else {
            System.out.println("Downloads not valid");
        }

        isFree = free;

        if (appCategory != null && !appCategory.trim().isEmpty()) {
            System.out.println("Valid Category");
            category = appCategory;
            isCategoryValid = true;
        } else {
            System.out.println("Category not valid");
        }

        if (appVersion != null && !appVersion.trim().isEmpty()) {
            System.out.println("Valid Version");
            version = appVersion;
            isVersionValid = true;
        } else {
            System.out.println("Version not valid");
        }

        isAdsSupported = adsSupport;

        if (isNameValid && isDeveloperValid && isSizeValid &&
            isRatingValid && isDownloadsValid &&
            isCategoryValid && isVersionValid) {

            isAppCreated = true;
            System.out.println("App Created Successfully");
        } else {
            System.out.println("App Creation Failed");
        }

        return isAppCreated;
    }

    public static void getAppDetails() {

        System.out.println("APP DETAILS ARE:");
        System.out.println("App Name: " + appName);
        System.out.println("Developer: " + developerName);
        System.out.println("Size (MB): " + appSize);
        System.out.println("Rating: " + rating);
        System.out.println("Downloads: " + downloads);
        System.out.println("Free: " + isFree);
        System.out.println("Category: " + category);
        System.out.println("Version: " + version);
        System.out.println("Ads Supported: " + isAdsSupported);
    }
}
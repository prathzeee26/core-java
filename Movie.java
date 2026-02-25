class Movie {

    static String movieName;
    static String director;
    static String producer;
    static double budget;
    static double rating;
    static String language;
    static int duration;

    public static boolean createMovie(String name, String directorName, String producerName,
                                      double movieBudget, double movieRating,
                                      String movieLanguage, int movieDuration) {

        boolean isMovieCreated = false;

        boolean isNameValid = false;
        boolean isDirectorValid = false;
        boolean isProducerValid = false;
        boolean isBudgetValid = false;
        boolean isRatingValid = false;
        boolean isLanguageValid = false;
        boolean isDurationValid = false;

        if (name != null && !name.trim().isEmpty()) {
            System.out.println("Valid Movie Name");
            movieName = name;
            isNameValid = true;
        } else {
            System.out.println("Movie Name not valid");
        }

        if (directorName != null && !directorName.trim().isEmpty()) {
            System.out.println("Valid Director Name");
            director = directorName;
            isDirectorValid = true;
        } else {
            System.out.println("Director Name not valid");
        }

        if (producerName != null && !producerName.trim().isEmpty()) {
            System.out.println("Valid Producer Name");
            producer = producerName;
            isProducerValid = true;
        } else {
            System.out.println("Producer Name not valid");
        }

        if (movieBudget > 0) {
            System.out.println("Valid Budget");
            budget = movieBudget;
            isBudgetValid = true;
        } else {
            System.out.println("Budget not valid");
        }

        if (movieRating >= 0 && movieRating <= 10) {
            System.out.println("Valid Rating");
            rating = movieRating;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (movieLanguage != null && !movieLanguage.trim().isEmpty()) {
            System.out.println("Valid Language");
            language = movieLanguage;
            isLanguageValid = true;
        } else {
            System.out.println("Language not valid");
        }

        if (movieDuration > 0) {
            System.out.println("Valid Duration");
            duration = movieDuration;
            isDurationValid = true;
        } else {
            System.out.println("Duration not valid");
        }

        if (isNameValid && isDirectorValid && isProducerValid &&
            isBudgetValid && isRatingValid &&
            isLanguageValid && isDurationValid) {

            isMovieCreated = true;
            System.out.println("Movie Created Successfully");
        } else {
            System.out.println("Movie Creation Failed");
        }

        return isMovieCreated;
    }

    public static void getMovieDetails() {

        System.out.println("MOVIE DETAILS ARE:");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Director: " + director);
        System.out.println("Producer: " + producer);
        System.out.println("Budget: " + budget);
        System.out.println("Rating: " + rating);
        System.out.println("Language: " + language);
        System.out.println("Duration (minutes): " + duration);
    }
}
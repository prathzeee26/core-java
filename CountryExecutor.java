class CountryExecutor {
    public static void main(String[] country) {
        String countryName = "India";
        String[] states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "United States";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Australia";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Canada";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Germany";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Brazil";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Japan";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "China";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "South Africa";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);

        countryName = "Mexico";
        states = Country.findStatesByCountry(countryName);
        Country.displayStates(states);
    }
}
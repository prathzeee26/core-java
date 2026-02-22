class Country {
    public static String[] findStatesByCountry(String countryName) {
        System.out.println("Invoked findStatesByCountry");
        if (countryName == "India") {
            String[] india = {"Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh","Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand","Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland","Odisha","Punjab","Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura","Uttar Pradesh","Uttarakhand","West Bengal"};
            System.out.println("India states found");
            return india;
        } else if (countryName == "United States") {
            String[] usa = {"Alabama","Alaska","Arizona","Arkansas","California","Colorado","Connecticut","Delaware","Florida","Georgia","Hawaii","Idaho","Illinois","Indiana","Iowa","Kansas","Kentucky","Louisiana","Maine","Maryland","Massachusetts","Michigan","Minnesota","Mississippi","Missouri","Montana","Nebraska","Nevada","New Hampshire","New Jersey","New Mexico","New York","North Carolina","North Dakota","Ohio","Oklahoma","Oregon","Pennsylvania","Rhode Island","South Carolina","South Dakota","Tennessee","Texas","Utah","Vermont","Virginia","Washington","West Virginia","Wisconsin","Wyoming"};
            System.out.println("USA states found");
            return usa;
        } else if (countryName == "Australia") {
            String[] australia = {"New South Wales","Queensland","South Australia","Tasmania","Victoria","Western Australia"};
            System.out.println("Australia states found");
            return australia;
        } else if (countryName == "Canada") {
            String[] canada = {"Alberta","British Columbia","Manitoba","New Brunswick","Newfoundland and Labrador","Nova Scotia","Ontario","Prince Edward Island","Quebec","Saskatchewan"};
            System.out.println("Canada provinces found");
            return canada;
        } else if (countryName == "Germany") {
            String[] germany = {"Bavaria","Berlin","Brandenburg","Bremen","Hamburg","Hesse","Lower Saxony","North Rhine-Westphalia","Saxony","Thuringia"};
            System.out.println("Germany states found");
            return germany;
        } else if (countryName == "Brazil") {
            String[] brazil = {"Acre","Alagoas","Amapa","Amazonas","Bahia","Ceara","Goias","Maranhao","Minas Gerais","Para","Parana","Pernambuco","Rio de Janeiro","Rio Grande do Sul","Sao Paulo"};
            System.out.println("Brazil states found");
            return brazil;
        } else if (countryName == "Japan") {
            String[] japan = {"Hokkaido","Aomori","Tokyo","Osaka","Kyoto","Hiroshima","Fukuoka"};
            System.out.println("Japan prefectures found");
            return japan;
        } else if (countryName == "China") {
            String[] china = {"Guangdong","Sichuan","Zhejiang","Jiangsu","Shandong","Henan","Hunan","Hubei"};
            System.out.println("China provinces found");
            return china;
        } else if (countryName == "South Africa") {
            String[] sa = {"Eastern Cape","Free State","Gauteng","KwaZulu-Natal","Limpopo","Mpumalanga","Northern Cape","North West","Western Cape"};
            System.out.println("South Africa provinces found");
            return sa;
        } else if (countryName == "Mexico") {
            String[] mexico = {"Chihuahua","Jalisco","Nuevo Leon","Puebla","Yucatan","Sonora","Baja California","Oaxaca"};
            System.out.println("Mexico states found");
            return mexico;
        } else {
            System.out.println(countryName + " not found");
        }
        return null;
    }
    public static void displayStates(String[] states) {

        System.out.println("Fetching states...");
        System.out.println("--------------------------------");

        if (states != null) {
            for (String state : states) {
                System.out.println(state);
            }
        }

        System.out.println("Above are the states list");
        System.out.println("--------------------------------");
    }
}
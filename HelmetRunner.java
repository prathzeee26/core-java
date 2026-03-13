class HelmetRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Helmet-----------\n");

        Helmet helmet1 = new Helmet();
        helmet1.size = 58;
        helmet1.weight = 2;
        helmet1.price = 1500;

        System.out.println("Size: "+helmet1.size+" Weight: "+helmet1.weight+" Price: "+helmet1.price);

        System.out.println("\n-----------Parameterized Constructor Helmet-----------");

        Helmet helmet2 = new Helmet(58,2,1500);
        System.out.println("Size: "+helmet2.size+" Weight: "+helmet2.weight+" Price: "+helmet2.price);

    }
}
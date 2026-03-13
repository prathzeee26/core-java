class CoffeeRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Coffee-----------\n");

        Coffee coffee1 = new Coffee();
        coffee1.temperature = 60;
        coffee1.quantity = 1;
        System.out.println("Coffee temperature: " + coffee1.temperature + " quantity: " + coffee1.quantity);

        Coffee coffee2 = new Coffee();
        coffee2.temperature = 65;
        coffee2.quantity = 2;
        System.out.println("Coffee temperature: " + coffee2.temperature + " quantity: " + coffee2.quantity);

        Coffee coffee3 = new Coffee();
        coffee3.temperature = 70;
        coffee3.quantity = 1;
        System.out.println("Coffee temperature: " + coffee3.temperature + " quantity: " + coffee3.quantity);

        Coffee coffee4 = new Coffee();
        coffee4.temperature = 75;
        coffee4.quantity = 2;
        System.out.println("Coffee temperature: " + coffee4.temperature + " quantity: " + coffee4.quantity);

        Coffee coffee5 = new Coffee();
        coffee5.temperature = 80;
        coffee5.quantity = 1;
        System.out.println("Coffee temperature: " + coffee5.temperature + " quantity: " + coffee5.quantity);


        System.out.println("\n-----------Parameterized Constructor Coffee-----------");

        Coffee c1 = new Coffee(60,1);
        System.out.println("Coffee temperature: " + c1.temperature + " quantity: " + c1.quantity);

        Coffee c2 = new Coffee(65,2);
        System.out.println("Coffee temperature: " + c2.temperature + " quantity: " + c2.quantity);

        Coffee c3 = new Coffee(70,1);
        System.out.println("Coffee temperature: " + c3.temperature + " quantity: " + c3.quantity);

        Coffee c4 = new Coffee(75,2);
        System.out.println("Coffee temperature: " + c4.temperature + " quantity: " + c4.quantity);

        Coffee c5 = new Coffee(80,1);
        System.out.println("Coffee temperature: " + c5.temperature + " quantity: " + c5.quantity);

    }
}
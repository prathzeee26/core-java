class BlanketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Blanket-----------\n");

        Blanket b1 = new Blanket();
        b1.length = 200;
        b1.width = 150;
        b1.weight = 3;
        b1.price = 1200;
        b1.layers = 2;
        b1.warmth = 5;

        System.out.println(b1.length+" "+b1.width+" "+b1.weight+" "+b1.price+" "+b1.layers+" "+b1.warmth);

        System.out.println("\n-----------Parameterized Constructor Blanket-----------");

        Blanket b2 = new Blanket(200,150,3,1200,2,5);
        System.out.println(b2.length+" "+b2.width+" "+b2.weight+" "+b2.price+" "+b2.layers+" "+b2.warmth);

    }
}
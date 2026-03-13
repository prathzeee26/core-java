class PocketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Pocket-----------\n");

        Pocket p1 = new Pocket();
        p1.depth = 10;
        p1.width = 8;
        p1.capacity = 5;
        System.out.println(p1.depth + " " + p1.width + " " + p1.capacity);


        System.out.println("\n-----------Parameterized Constructor Pocket-----------");

        Pocket p2 = new Pocket(10,8,5);
        System.out.println(p2.depth + " " + p2.width + " " + p2.capacity);

    }
}
class NecklaceRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Necklace-----------\n");

        Necklace n1 = new Necklace();
        n1.v1 = 1;
        n1.v2 = 2;
        n1.v3 = 3;
        n1.v4 = 4;
        n1.v5 = 5;

        System.out.println(n1.v1+" "+n1.v2+" "+n1.v3+" "+n1.v4+" "+n1.v5);

        System.out.println("\n-----------Parameterized Constructor Necklace-----------");

        Necklace n2 = new Necklace(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
        System.out.println(n2.v1+" "+n2.v2+" "+n2.v3+" "+n2.v4+" "+n2.v5);

    }
}
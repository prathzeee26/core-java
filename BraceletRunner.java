class BraceletRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Bracelet-----------\n");

        Bracelet br1 = new Bracelet();
        br1.v1 = 1;
        br1.v2 = 2;
        br1.v3 = 3;
        br1.v4 = 4;
        br1.v5 = 5;

        System.out.println(br1.v1+" "+br1.v2+" "+br1.v3+" "+br1.v4+" "+br1.v5);

        System.out.println("\n-----------Parameterized Constructor Bracelet-----------");

        Bracelet br2 = new Bracelet(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
        System.out.println(br2.v1+" "+br2.v2+" "+br2.v3+" "+br2.v4+" "+br2.v5);

    }
}
class RacketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Racket-----------\n");

        Racket r1 = new Racket();
        r1.v1 = 1;
        r1.v2 = 2;
        r1.v3 = 3;
        r1.v4 = 4;
        r1.v5 = 5;
        r1.v6 = 6;
        r1.v7 = 7;
        r1.v8 = 8;
        r1.v9 = 9;
        r1.v10 = 10;

        System.out.println(r1.v1+" "+r1.v2+" "+r1.v3+" "+r1.v4+" "+r1.v5+" "+r1.v6+" "+r1.v7+" "+r1.v8+" "+r1.v9+" "+r1.v10);

        System.out.println("\n-----------Parameterized Constructor Racket-----------");

        Racket r2 = new Racket(1,2,3,4,5,6,7,8,9,10);
        System.out.println(r2.v1+" "+r2.v2+" "+r2.v3+" "+r2.v4+" "+r2.v5+" "+r2.v6+" "+r2.v7+" "+r2.v8+" "+r2.v9+" "+r2.v10);

    }
}
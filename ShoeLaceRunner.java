class ShoeLaceRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor ShoeLace-----------\n");

        ShoeLace s1 = new ShoeLace();
        s1.v1 = 1;
        s1.v2 = 2;
        s1.v3 = 3;
        s1.v4 = 4;
        s1.v5 = 5;
        s1.v6 = 6;
        s1.v7 = 7;
        s1.v8 = 8;
        s1.v9 = 9;
        s1.v10 = 10;

        System.out.println(s1.v1+" "+s1.v2+" "+s1.v3+" "+s1.v4+" "+s1.v5+" "+s1.v6+" "+s1.v7+" "+s1.v8+" "+s1.v9+" "+s1.v10);

        System.out.println("\n-----------Parameterized Constructor ShoeLace-----------");

        ShoeLace s2 = new ShoeLace(1,2,3,4,5,6,7,8,9,10);
        System.out.println(s2.v1+" "+s2.v2+" "+s2.v3+" "+s2.v4+" "+s2.v5+" "+s2.v6+" "+s2.v7+" "+s2.v8+" "+s2.v9+" "+s2.v10);

    }
}
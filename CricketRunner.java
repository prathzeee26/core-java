class CricketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Cricket-----------\n");

        Cricket cricket1 = new Cricket();
        cricket1.v1 = 1;
        cricket1.v2 = 2;
        cricket1.v3 = 3;
        cricket1.v4 = 4;
        cricket1.v5 = 5;
        cricket1.v6 = 6;
        cricket1.v7 = 7;
        cricket1.v8 = 8;
        cricket1.v9 = 9;
        cricket1.v10 = 10;
        cricket1.v11 = 11;
        cricket1.v12 = 12;
        cricket1.v13 = 13;
        cricket1.v14 = 14;
        cricket1.v15 = 15;
        cricket1.v16 = 16;
        cricket1.v17 = 17;
        cricket1.v18 = 18;
        cricket1.v19 = 19;
        cricket1.v20 = 20;

        System.out.println(cricket1.v1+" "+cricket1.v2+" "+cricket1.v3+" "+cricket1.v4+" "+cricket1.v5+" "+cricket1.v6+" "+cricket1.v7+" "+cricket1.v8+" "+cricket1.v9+" "+cricket1.v10+" "+cricket1.v11+" "+cricket1.v12+" "+cricket1.v13+" "+cricket1.v14+" "+cricket1.v15+" "+cricket1.v16+" "+cricket1.v17+" "+cricket1.v18+" "+cricket1.v19+" "+cricket1.v20);

        System.out.println("\n-----------Parameterized Constructor Cricket-----------");

        Cricket c1 = new Cricket(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
        System.out.println(c1.v1+" "+c1.v2+" "+c1.v3+" "+c1.v4+" "+c1.v5+" "+c1.v6+" "+c1.v7+" "+c1.v8+" "+c1.v9+" "+c1.v10+" "+c1.v11+" "+c1.v12+" "+c1.v13+" "+c1.v14+" "+c1.v15+" "+c1.v16+" "+c1.v17+" "+c1.v18+" "+c1.v19+" "+c1.v20);

    }
}
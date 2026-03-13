class JacketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Jacket-----------\n");

        Jacket j1 = new Jacket();
        j1.size = 40;
        j1.price = 2000;
        j1.pockets = 4;
        j1.weight = 2;
        j1.length = 60;
        System.out.println(j1.size + " " + j1.price + " " + j1.pockets + " " + j1.weight + " " + j1.length);


        System.out.println("\n-----------Parameterized Constructor Jacket-----------");

        Jacket j2 = new Jacket(40,2000,4,2,60);
        System.out.println(j2.size + " " + j2.price + " " + j2.pockets + " " + j2.weight + " " + j2.length);

    }
}
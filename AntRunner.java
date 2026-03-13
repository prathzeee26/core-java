class AntRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Ant-----------\n");

        Ant ant1 = new Ant();
        ant1.legs = 6;
        ant1.weight = 1;
        ant1.speed = 3;
        System.out.println("Ant legs: " + ant1.legs + " weight: " + ant1.weight + " speed: " + ant1.speed);

        Ant ant2 = new Ant();
        ant2.legs = 6;
        ant2.weight = 2;
        ant2.speed = 4;
        System.out.println("Ant legs: " + ant2.legs + " weight: " + ant2.weight + " speed: " + ant2.speed);

        Ant ant3 = new Ant();
        ant3.legs = 6;
        ant3.weight = 1;
        ant3.speed = 5;
        System.out.println("Ant legs: " + ant3.legs + " weight: " + ant3.weight + " speed: " + ant3.speed);


        System.out.println("\n-----------Parameterized Constructor Ant-----------");

        Ant a1 = new Ant(6,1,3);
        System.out.println("Ant legs: " + a1.legs + " weight: " + a1.weight + " speed: " + a1.speed);

        Ant a2 = new Ant(6,2,4);
        System.out.println("Ant legs: " + a2.legs + " weight: " + a2.weight + " speed: " + a2.speed);

        Ant a3 = new Ant(6,1,5);
        System.out.println("Ant legs: " + a3.legs + " weight: " + a3.weight + " speed: " + a3.speed);

    }
}
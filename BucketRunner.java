class BucketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Bucket-----------\n");

        Bucket bucket1 = new Bucket();
        bucket1.capacity = 10;
        bucket1.height = 20;
        bucket1.radius = 8;
        bucket1.weight = 2;
        bucket1.price = 150;
        System.out.println(bucket1.capacity + " " + bucket1.height + " " + bucket1.radius + " " + bucket1.weight + " " + bucket1.price);

        Bucket bucket2 = new Bucket();
        bucket2.capacity = 15;
        bucket2.height = 25;
        bucket2.radius = 9;
        bucket2.weight = 3;
        bucket2.price = 200;
        System.out.println(bucket2.capacity + " " + bucket2.height + " " + bucket2.radius + " " + bucket2.weight + " " + bucket2.price);


        System.out.println("\n-----------Parameterized Constructor Bucket-----------");

        Bucket b1 = new Bucket(10,20,8,2,150);
        System.out.println(b1.capacity + " " + b1.height + " " + b1.radius + " " + b1.weight + " " + b1.price);

        Bucket b2 = new Bucket(15,25,9,3,200);
        System.out.println(b2.capacity + " " + b2.height + " " + b2.radius + " " + b2.weight + " " + b2.price);

    }
}
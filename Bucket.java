class Bucket {

    int capacity;
    int height;
    int radius;
    int weight;
    int price;

    Bucket() {
        System.out.println("Default constructor invoked");
    }

    Bucket(int capacity, int height, int radius, int weight, int price) {
        this.capacity = capacity;
        this.height = height;
        this.radius = radius;
        this.weight = weight;
        this.price = price;
    }
}
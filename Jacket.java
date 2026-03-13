class Jacket {

    int size;
    int price;
    int pockets;
    int weight;
    int length;

    Jacket() {
        System.out.println("Default constructor invoked");
    }

    Jacket(int size, int price, int pockets, int weight, int length) {
        this.size = size;
        this.price = price;
        this.pockets = pockets;
        this.weight = weight;
        this.length = length;
    }
}
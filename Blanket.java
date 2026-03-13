class Blanket {

    int length;
    int width;
    int weight;
    int price;
    int layers;
    int warmth;

    Blanket() {
        System.out.println("Default constructor invoked");
    }

    Blanket(int length,int width,int weight,int price,int layers,int warmth) {

        this.length = length;
        this.width = width;
        this.weight = weight;
        this.price = price;
        this.layers = layers;
        this.warmth = warmth;
    }
}
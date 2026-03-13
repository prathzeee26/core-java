class Coffee {

    int temperature;
    int quantity;

    Coffee() {
        System.out.println("Default constructor invoked");
    }

    Coffee(int temperature, int quantity) {
        this.temperature = temperature;
        this.quantity = quantity;
    }
}
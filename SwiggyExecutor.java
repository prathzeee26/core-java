class SwiggyExecutor {
    public static void main(String[] args) {

        double price = Swiggy.getPrice("nonveggrillplatter");
        System.out.println("Price is:" + price);

    }
}

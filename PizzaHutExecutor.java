class PizzaHutExecutor{
public static void main(String[] args){
double price=PizzaHut.getPrice("chickensandwichcombo");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
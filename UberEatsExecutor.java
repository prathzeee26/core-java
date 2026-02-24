class UberEatsExecutor{
public static void main(String[] args){
double price=UberEats.getPrice("pepperonipizza");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
class ZomatoExecutor{
public static void main(String[] args){
double price=Zomato.getPrice("schezwanrice");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
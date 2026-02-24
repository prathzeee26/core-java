class DominosExecutor{
public static void main(String[] args){
double price=Dominos.getPrice("peppypaneerpizza");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
class InstaMartExecutor{
public static void main(String[] args){
double price=InstaMart.getPrice("vegclub sandwich");
int quantity=4;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
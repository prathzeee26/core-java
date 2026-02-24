class BurgerKingExecutor{
public static void main(String[] args){
double price=BurgerKing.getPrice("paneerkingburger");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
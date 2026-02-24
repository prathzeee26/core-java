class ZeptoExecutor{
public static void main(String[] args){
double price=Zepto.getPrice("butterscotchbrowniecup");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
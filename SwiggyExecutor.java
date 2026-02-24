class SwiggyExecutor{
public static void main(String[] args){
double price=Swiggy.getPrice("nonveggrillplatter");
int quantity=3;
double finalAmount=price*quantity;
System.out.println("Final Bill:"+finalAmount);
}
}
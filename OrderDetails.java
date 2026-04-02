class OrderDetails{
private int orderID;
private String productName;
private double price;
private int quantity;
private String orderDate;
private String deliveryStatus;
private String paymentMethod;

public void setOrderID(int orderID){
this.orderID=orderID;
}
public int getOrderID(){
return this.orderID;
}

public void setProductName(String productName){
this.productName=productName;
}
public String getProductName(){
return this.productName;
}

public void setPrice(double price){
this.price=price;
}
public double getPrice(){
return this.price;
}

public void setQuantity(int quantity){
this.quantity=quantity;
}
public int getQuantity(){
return this.quantity;
}

public void setOrderDate(String orderDate){
this.orderDate=orderDate;
}
public String getOrderDate(){
return this.orderDate;
}

public void setDeliveryStatus(String deliveryStatus){
this.deliveryStatus=deliveryStatus;
}
public String getDeliveryStatus(){
return this.deliveryStatus;
}

public void setPaymentMethod(String paymentMethod){
this.paymentMethod=paymentMethod;
}
public String getPaymentMethod(){
return this.paymentMethod;
}
}
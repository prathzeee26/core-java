class Grinder{
 static boolean isConnected;
	static boolean onOrOff(){
	if(isConnected==false){
	isConnected=true;
	System.out.println("The Grinder is turned on!!");
	}else if(isConnected==true){
	isConnected=false;
	System.out.println("The Grinder is turned off!!");
	
	}
	
return isConnected;
}
}
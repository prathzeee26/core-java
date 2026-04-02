class ApplicationExecutor{
public static void main(String[] args){
ApplicationInfo appInfo=new ApplicationInfo();

appInfo.setAppID(1);
appInfo.setName("Instagram");
appInfo.setVersion("2.5");
appInfo.setRequiredOS("android");
appInfo.setDownloads("3000000000+");
appInfo.setPermission("camera,location");
appInfo.setAppDescription("social media");

int ID=appInfo.getAppID();
System.out.println("App id is:"+ID);
String name=appInfo.getAppName();
System.out.println("app name is:"+name);
String vers=appInfo.getVersion();
System.out.println("app version is:"+vers);
String os=appInfo.getRequiredOS();
System.out.println("required OS is:"+os);
String download=appInfo.getDownloads();
System.out.println("downloads:"+download);
String permission=appInfo.getPermission();
System.out.println("permission given:"+permission);
String desc=appInfo.getAppDescription();
System.out.println("app description is:"+desc);
}
}

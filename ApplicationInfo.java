class ApplicationInfo{
private int appID;
private String appName;
private String version;
private String requiredOS;
private String downloads;
private String permission;
private String appDescription;

public void setAppID(int appID){
this.appID=appID;
}
public int getAppID(){
return this.appID;
}
public void setName(String appName){
this.appName=appName;
}
public String getAppName(){
return this.appName;
}
public void setVersion(String version){
this.version=version;
}
public String getVersion(){
return this.version;
}
public void setRequiredOS(String requiredOS){
this.requiredOS=requiredOS;
}
public String getRequiredOS(){
return this.requiredOS;
}
public void setDownloads(String downloads){
	this.downloads=downloads;
}
public String getDownloads(){
	return this.downloads;
}
public void setPermission(String permission){
	this.permission=permission;
}
public String getPermission(){
	return this.permission;
}
public void setAppDescription(String appDescription){
	this.appDescription=appDescription;
}
public String getAppDescription(){
	return this.appDescription;
}
}
	
	

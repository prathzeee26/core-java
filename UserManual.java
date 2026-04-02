class UserManual{
private int manualID;
private String productName;
private String version;
private String author;
private String language;
private String pages;
private String description;

public void setManualID(int manualID){
this.manualID=manualID;
}
public int getManualID(){
return this.manualID;
}

public void setProductName(String productName){
this.productName=productName;
}
public String getProductName(){
return this.productName;
}

public void setVersion(String version){
this.version=version;
}
public String getVersion(){
return this.version;
}

public void setAuthor(String author){
this.author=author;
}
public String getAuthor(){
return this.author;
}

public void setLanguage(String language){
this.language=language;
}
public String getLanguage(){
return this.language;
}

public void setPages(String pages){
this.pages=pages;
}
public String getPages(){
return this.pages;
}

public void setDescription(String description){
this.description=description;
}
public String getDescription(){
return this.description;
}
}
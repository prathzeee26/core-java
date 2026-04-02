class PassportUser{
private int passportID;
private String userName;
private String nationality;
private String passportType;
private String issueDate;
private String expiryDate;
private String address;

public void setPassportID(int passportID){
this.passportID=passportID;
}
public int getPassportID(){
return this.passportID;
}

public void setUserName(String userName){
this.userName=userName;
}
public String getUserName(){
return this.userName;
}

public void setNationality(String nationality){
this.nationality=nationality;
}
public String getNationality(){
return this.nationality;
}

public void setPassportType(String passportType){
this.passportType=passportType;
}
public String getPassportType(){
return this.passportType;
}

public void setIssueDate(String issueDate){
this.issueDate=issueDate;
}
public String getIssueDate(){
return this.issueDate;
}

public void setExpiryDate(String expiryDate){
this.expiryDate=expiryDate;
}
public String getExpiryDate(){
return this.expiryDate;
}

public void setAddress(String address){
this.address=address;
}
public String getAddress(){
return this.address;
}
}
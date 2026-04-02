class UserAccount{
    private int userID;
    private String appName;
    private String userName;
    private String userEmail;
    private Long userPhNo;
    private String appPermission;
    private String appDescription;

    public void setUserID(int userID){
        this.userID = userID;
    }
    public int getUserID(){
        return this.userID;
    }

    public void setAppName(String appName){
        this.appName = appName;
    }
    public String getAppName(){
        return this.appName;
    }

    public void setUserName(String userName){
        this.userName = userName;
    }
    public String getUserName(){
        return this.userName;
    }

    public void setUserEmail(String userEmail){
        this.userEmail = userEmail;
    }
    public String getUserEmail(){
        return this.userEmail;
    }

    public void setUserPhNo(Long userPhNo){
        this.userPhNo = userPhNo;
    }
    public Long getUserPhNo(){
        return this.userPhNo;
    }

    public void setAppPermission(String appPermission){
        this.appPermission = appPermission;
    }
    public String getAppPermission(){
        return this.appPermission;
    }

    public void setAppDescription(String appDescription){
        this.appDescription = appDescription;
    }
    public String getAppDescription(){
        return this.appDescription;
    }
}
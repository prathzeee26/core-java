class Player{
private int playerID;
private String playerName;
private String sport;
private int age;
private String team;
private String position;
private int matches;

public void setPlayerID(int playerID){
this.playerID=playerID;
}
public int getPlayerID(){
return this.playerID;
}

public void setPlayerName(String playerName){
this.playerName=playerName;
}
public String getPlayerName(){
return this.playerName;
}

public void setSport(String sport){
this.sport=sport;
}
public String getSport(){
return this.sport;
}

public void setAge(int age){
this.age=age;
}
public int getAge(){
return this.age;
}

public void setTeam(String team){
this.team=team;
}
public String getTeam(){
return this.team;
}

public void setPosition(String position){
this.position=position;
}
public String getPosition(){
return this.position;
}

public void setMatches(int matches){
this.matches=matches;
}
public int getMatches(){
return this.matches;
}
}
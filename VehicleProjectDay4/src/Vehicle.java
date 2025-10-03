import java.util.Date;

public class Vehicle {
private int id;
private String name;
private String type;
private Date dop;

public Vehicle() {
	id=0;
	name=null;
	type=null;
	dop=null;
}

public Vehicle(int id, String nm, String ty, Date dp) {
	this.id=id;
	name=nm;
	type=ty;
	dop=dp;
	}

public void setId(int id) {
	this.id=id;
}
public void setName(String n) {
	name=n;
}
public void setType(String t) {
	type=t;
}
public void setDate(Date d) {
	dop=d;
}

public int getId() {
	return id;
}

public String getName() {
	return name;
}
public String getType() {
	return type;
}

public Date getDate() {
	return dop;
}

public String toString() {
	return "Id: "+id+" Name "+name+" Type "+type+" Dop "+dop;
}















}

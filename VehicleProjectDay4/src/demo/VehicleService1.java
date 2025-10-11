package demo;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class VehicleService1 {
	static Vehicle1[] veharr;
	static int cnt;
	static {
		veharr=new Vehicle1[100];
		veharr[0]= new Vehicle1(10,"Pratik","2 wheeler",new Date(2020-12-12));
		veharr[1]= new Vehicle1(10,"pranit","3 wheeler",new Date(2021-11-12));
		veharr[2]= new Vehicle1(10,"pranav","4 wheeler",new Date(2022-10-12));
	}
public static boolean AddNewVehicle() {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter Id");
	int vid = sc.nextInt();
	sc.nextLine();
	System.out.println("enter Name");
	String nm=sc.nextLine();
	sc.nextLine();
	System.out.println("enter Type");
	String vtype=sc.nextLine();
	sc.nextLine();
	System.out.println("enter Dop(dd/mm/yyyy)");
	String dop=sc.next();
	SimpleDateFormat sdf = new SimpleDateFormat();
	Date bdop=null;
    try {
		bdop=sdf.parse(dop);
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    
    Vehicle1 v = new Vehicle1(vid,nm,vtype,bdop);
    if(cnt==veharr.length) {
		return false;
	}else {
		veharr[cnt]=v;
		cnt++;
		return true;
	}
}
public static void displayAll() {
	/*for(Student s:studarr) {
		if(s==null)
			break;
		else
			System.out.println(s);
	}*/
	for(int i=0;i<cnt;i++) {
		System.out.println(veharr[i]);
	}


}
}

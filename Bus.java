public class Bus{
String name;
String brandname;
String details;
int seat;
String drivername;
int wheels;
int year;
void details()
{
System.out.println("Name is :  " +name);
System.out.println("BrandName is :  " +brandname);

System.out.println("Details are :  " +details);
System.out.println("Seat is :  " +seat);

System.out.println("Drivername is :  " +drivername);

System.out.println("Wheels is :  " +wheels);

System.out.println("Year is :  " +year);

}
public static void main(String args[]){
Bus bu=new Bus();
bu.name="busbus";
bu.brandname="bmw";
bu.details="This is a premium model";
bu.seat=1;
bu.drivername="arun";
bu.wheels=4;
bu.year=2024;
bu.details();
}
}


 

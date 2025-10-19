public class Author{
String name;
int year;
int price;
void details()
{
System.out.println("name is" +name+ "year is" +year+ "price is" +price);
}
public static void main(String args[])
{
Author ob=new Author();
ob.year=2000;
ob.name="SSS";
ob.price=10000;
ob.details();
}
}
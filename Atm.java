import java.util.Scanner;
public class Atm
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the pin");
int pin=sc.nextInt();
if(pin==1234)
{
System.out.println("Your current balance is 20000");
}
else{
System.out.println("Invalid Pin");
}
}
}

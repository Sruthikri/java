import java.util.Scanner;
public class Balance{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the balance amount");
int balance=sc.nextInt();
System.out.println("Choose an option");
int option=sc.nextInt();
switch(option){
case 1:
System.out.println("The balance is:" + balance);
break;
case 2:
System.out.println("Enter the amount to be withdrawed:");
int withdraw=sc.nextInt();
int bal=balance-withdraw;
System.out.println("The balance is:" +bal);
break;
case 3:
System.out.println("Enter the amount to be deposited:");
int deposit=sc.nextInt();
int ba= balance+deposit;
System.out.println("The balance is:" +ba);
break;
default:
System.out.println("exit");
}
}
}


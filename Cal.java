import java.util.Scanner;
public class Cal{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter num1");
int num1=sc.nextInt();
System.out.println("Enter num2");
int num2=sc.nextInt();
System.out.println("Enter your choice");
int choice=sc.nextInt();
switch(choice)
{
case 1:
int num3=num1+num2;
System.out.println(+num3);
break;
case 2:
int num4=num1-num2;
System.out.println(+num4);
break;

case 3:
int num5=num1*num2;
System.out.println(+num5);
break;

case 4:
int num6=num1/num2;
System.out.println(+num6);
break;

case 5:
int num7=num1%num2;
System.out.println(+num7);
break;
default:
System.out.println("invalid choice");
}
}
}



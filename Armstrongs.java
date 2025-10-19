import java.util.Scanner;
public class Armstrongs{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int choice=sc.nextInt();
int org=num;
int result=0;
switch(choice){
case 1:
while(num!=0)
{
int digit=num%10;
result=result+(digit*digit*digit);
num=num/10;
}
if(org==result)
{
System.out.println("Armstrong number");
}
else{
System.out.println("not armstrong number");
}
break;
case 2:
while(num!=0)
{
int digit=num%10;
result=result+(digit*digit*digit*digit);
num=num/10;
}
if(org==result)
{
System.out.println("Armstrong number");
}
else{
System.out.println("not armstrong number");
}

break;
case 3:
while(num!=0)
{
int digit=num%10;
result=result+(digit*digit);
num=num/10;
}
if(org==result)
{
System.out.println("Armstrong number");
}
else{
System.out.println("not armstrong number");
}

break;
case 4:
while(num!=0)
{
int digit=num%10;
result=result+(digit);
num=num/10;
}
if(org==result)
{
System.out.println("Armstrong number");
}
else{
System.out.println("not armstrong number");
}

break;
default:
System.out.println("invalid");

}

}
}





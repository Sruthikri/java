import java.util.Scanner;
public class Cal2{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter num1");
int num1=sc.nextInt();
System.out.println("Enter num2");
int num2=sc.nextInt();
System.out.println("Enter the operator");
int ope=sc.nextInt();
if(ope==1){
int num3=num1+num2;
System.out.println(+num3);
}
else if(ope==2){
int num4=num1-num2;
System.out.println(+num4);
}
else if(ope==3){
int num5=num1*num2;
System.out.println(+num5);
}
else if(ope==4){
int num6=num1/num2;
System.out.println(+num6);
}
else if(ope==5){
int num7=num1%num2;
System.out.println(+num7);
}
else{
System.out.println("invalid");
}
}
}
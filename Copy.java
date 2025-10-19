import java.util.Scanner;
public class Copy{
public static void main(String[] args)
{
int a[]=new int[6];
int b[]=new int[6];
Scanner sc=new Scanner(System.in);
System.out.println("Enter the elements of the array");
for(int i=0;i<a.length;i++)
{
a[i]=sc.nextInt();

}
for(int i=0;i<a.length;i++)
{
b[i]=a[i];
}
for(int i=0;i<b.length;i++){
System.out.println("The copied element is"+b[i]);
}
}
}
public class Boo{
public static void main(String[] args){
for(int i=1;i<=5;i++)
{
for(int k=1;k<=5-i;k++)
{
System.out.print(" ");
}
for(int j=1;j<=i;j++)
{
if(j%2==0)
{
System.out.print("0");
}
else{
System.out.print("1");
}
if(j!=i)
{
System.out.print(" ");
}

}
System.out.println();
}
}
}

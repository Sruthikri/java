public class Armstrong{
public static void main(String[] args)
{
int num=153;
int org=num;
int result=0;
while(num!=0)
{
int digit=num%10;
result=result+(digit*digit*digit);
num=num/10;
}
if(org==result)
{
System.out.println("Armstrong");
}
else{
System.out.println(" not Armstrong");
}
}
}

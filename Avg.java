public class Avg{
public static void main(String[] args)
{
int arr[]={1,7,8,9,12,24};
int sum=0;
for(int i=0;i<arr.length;i++)

{
sum=sum+arr[i];
}
double avg=sum/arr.length;
System.out.println(sum);
System.out.println(avg);

}
}

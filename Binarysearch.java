import java.util.*;
public class Binarysearch{
public static void main(String[] args)
{
int arr[]={1,2,3,4,5,6};
int key=3;
int mid;
System.out.println("original array:"+Arrays.toString(arr));
for(int i=1;i<=5;i++)
{
mid=arr.length/2;
if(mid==key)
{
System.out.println(mid);
}
}
}
}








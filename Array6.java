public class Array6{
public static void main(String[] args)
{
int arr[] []={{1,2,3},{4,5,6},{7,8,9}};
int ar[] []={{10,11,12},{13,14,15},{16,17,18}};
int b[] []=new int [3] [3];
for(int i=0;i<3;i++)
{
for(int j=0;j<3;j++)
{
b[i][j]=arr[i][j]+ar[i][j];
System.out.print(" "+b[i]);
}
System.out.println();
}
}
}


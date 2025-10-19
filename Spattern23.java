public class Spattern23{
public static void main(String[] args)
{
int rows=4;
int cols=5;
for(int i=0;i<rows;i++)
{
char st=(char)('A'+i);
for(int j=1;j<cols;j++)
{
System.out.print(st+""+j+" ");
}
System.out.println();
}
}
}
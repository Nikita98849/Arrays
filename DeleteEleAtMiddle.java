import java.util.*;

public class DeleteEleAtMiddle
{
	public static void main(String[] args) {
		
		int a1[]={10,20,30,40,50};

		a1=DeleteEleAtEnd(a1);
		System.out.println(Arrays.toString(a1));

	}
	public static int[] DeleteEleAtEnd(int []a1)
	{
		int index=a1.length/2;
		int c[]=new int[a1.length-1];

		for(int i=0;i<c.length;i++)
		{
            if(i<index) c[i]=a1[i];
            else c[i]=a1[i+1];
		}
		return c;
	}
 
}
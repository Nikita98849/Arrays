import java.util.*;

public class AddArray
{
	public static void main(String[] args) {
		
		int a[]={10,20,30,40,50,60};
		int b[]={70,80,90};

		System.out.println("Before :"+Arrays.toString(a));
		System.out.println("Before :"+Arrays.toString(b));


		   a=addElement(a,b,3);
		   System.out.println("After :"+Arrays.toString(a));
	}

	public static int[] addElement(int[]a,int []b,int index)
	{
		if(index<0 || index>a.length)
		{
			System.out.println("INVALID INDEX");
			return a;
		}
		i--;
		int c[]=new int[a.length+b.length];

		for(int i=0,j=0;i<c.length;i++)
		{
			if(i<index)
			{
				c[i]=a[i];
			}
			else if(i==index && j<b.length)
			{
				c[i]=b[j++];
				index++;
			}
			else 
			{
				c[i]=a[i-b.length];
			}
		}
		return c;
	}
}
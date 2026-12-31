import java.util.*;

public class InsertMultipleEleOfStart
{
	public static void main(String[] args) {
		
		int a1[]={10,20,30,40,50};  //len-5
		int a2[]={60,70,80};         //len-3
	    System.out.println("Before :"+Arrays.toString(a1));
	    System.out.println("Before :"+Arrays.toString(a2));

	    a1=addElement(a1,a2);

		System.out.println("After :"+Arrays.toString(a1));

	}

	public static int[] addElement(int a1[],int a2[])
	{
		int c[]=new int[a1.length+a2.length];
		for(int i=0,j=0;i<c.length;i++)
		{
			if(i<a2.length) c[i]=a2[i];
			else c[i]=a1[j++];
		}
		return c;
	}
}
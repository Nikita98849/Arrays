import java.util.*;

public class InsertMultipleEleOfUserSpeci
{
	public static void main(String[] args) {
		
		int a1[]={10,20,30,40,50};  //len-5
		int a2[]={60,70,80};         //len-3
	    System.out.println("Before :"+Arrays.toString(a1));
	    System.out.println("Before :"+Arrays.toString(a2));

        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the index :");
		int index=sc.nextInt();
      
	    a1=addElement(a1,a2,index);

		System.out.println("After :"+Arrays.toString(a1));
	}
	public static int[] addElement(int a1[],int a2[],int index)
	{
		if(index<0 || index>a1.length)
		{
			System.out.println("Invalid length");
			return a1;
		}
		int c[]=new int[a1.length+a2.length];
		for(int i=0,j=0;i<c.length;i++)
		{

			if(i<index)
             {
             	c[i]=a1[i];
		     }
		     else if(i==index && j<a2.length)
		     {
		     	c[i]=a2[j++];
		     	index++;
		     }
		     else 
		     {
		     	c[i]=a1[i-a2.length];
		     }
		}
		return c;
	}
}
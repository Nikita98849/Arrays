import java.util.*;

public class InsertEleOfUserSpeci
{
	public static void main(String[] args) {
		
		        //  0  1  2  3  4
		int arr[]={10,20,30,40,50};
	    System.out.println("Before :"+Arrays.toString(arr));

         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the index :");
		int index=sc.nextInt();
		int newele=70;
		arr=addElement(arr,newele,index);
		System.out.println("After :"+Arrays.toString(arr));

	}
	public static int[] addElement(int arr[],int newele,int index)
	{

		int newArr[]=new int[arr.length+1];
		for(int i=0;i<newArr.length;i++)
		{
			if(i<index) newArr[i]=arr[i];
			else if(i==index) newArr[i]=newele;
			else newArr[i]=arr[i-1];
		}
		
		return newArr;
	}
}
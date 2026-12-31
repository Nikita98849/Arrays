import java.util.*;

public class InsertEleOfEnd
{
	public static void main(String[] args) {
		
		int arr[]={10,20,30,40,50};
	    System.out.println("Before :"+Arrays.toString(arr));

		int newele=70;
		arr=addElement(arr,newele);
		System.out.println("After :"+Arrays.toString(arr));

	}
	public static int[] addElement(int arr[],int newele)
	{
		int newArr[]=new int[arr.length+1];
		for(int i=0;i<arr.length;i++)
		{
			newArr[i]=arr[i];
		}
		newArr[newArr.length-1]=newele;

		return newArr;
	}
}
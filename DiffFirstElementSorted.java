import java.util.*;

public class DiffFirstElementSorted     //sorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));

		int min1=arr[0];
		int max1=arr[arr.length-1];
		System.out.println("Difference Between First Largest And First Smallest Element :"+(max1-min1));


	}
}

import java.util.*;

public class CharExample
{
	public static void main(String[] args) {
		
		char arr[]=new char[26];

        char ch='A';
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=ch++;
			
		}
		System.out.println(Arrays.toString(arr));

		System.out.println("----------------------------------------------------------");

		char arr2[]=new char[26];
         for(int i=0,j=65;i<arr2.length;i++,j++)
         {
             arr2[i]=(char)j;
         }
         System.out.println(Arrays.toString(arr2));
		 System.out.println("----------------------------------------------------------");

		char arr3[]= new char[26];
		for(int i=0,j=90;i<arr3.length;i++)
		{
			arr3[i]=(char)j--;
		}
		System.out.println(Arrays.toString(arr3));
		System.out.println("----------------------------------------------------------");

		String arr4[]= new String[26];
		for(int i=0,j=65,k=97;i<arr3.length;i++)
		{
			arr4[i]=(char)j++ + "" +(char)k++;
		}
		System.out.println(Arrays.toString(arr4));
		System.out.println("----------------------------------------------------------");


		String arr5[]= new String[26];
		for(int i=0,j=65,k=122;i<arr3.length;i++)
		{
			arr5[i]=(char)j++ + "" +(char)k--;
		}
		System.out.println(Arrays.toString(arr5));
		System.out.println("----------------------------------------------------------");

	}
}
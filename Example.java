import java.util.*;
public class Example
{
	public static void main(String[] args) {
		int [] arr=new int[5];

		System.out.println(Arrays.toString(arr));
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
        
        //USing for loop
		for(int i=0;i<arr.length;i++)
		{
		    System.out.print(arr[i]+" ");
		}

         System.out.println("\n----------------------");


		//using while loop
		int i=0;
        while(i<arr.length)
        {
        	System.out.print(arr[i++]+" ");
        }

        System.out.println("\n----------------------");

        //using do-while loop
        int j=0;
        do{
        	System.out.print(arr[j++]+" ");
        }while(j<arr.length);

         System.out.println("\n----------------------");
   
        //forEach loop
         for(int ele:arr)
         {
         	System.out.print(ele+" ");
         }

          System.out.println("\n----------------------");



	}
}
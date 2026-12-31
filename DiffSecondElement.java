import java.util.*;

public class DiffSecondElement    //sorted
{
	public static void main(String[] args) {
		
		int arr[]={10,9,30,9,20,10,38,90,90,95,9,90,95};
		//for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

         Arrays.sort(arr);
         System.out.println(Arrays.toString(arr));

         int min1=Integer.MAX_VALUE,min2=min1;
         int max1=Integer.MIN_VALUE,max2=max1;

         min1=arr[0];
         max1=arr[arr.length-1];
         
         //Maximum2
         for(int i=arr.length-2;i>=0;i--)
         {
         	if(arr[i]!=max1)
         	{
         		max2=arr[i];
         		break;
         	}
         }

        //Minimum2
        for(int i=1;i<arr.length;i++)
        {
        	if(arr[i]!=min1)
        	{
        		min2=arr[i];
        		break;
        	}
        }

         System.out.println("Max2 :"+max2);
         System.out.println("Min2 :"+min2);
         System.out.println("Difference Between Second Largest And Second smallest Elements :"+(max2-min2));

	}
}
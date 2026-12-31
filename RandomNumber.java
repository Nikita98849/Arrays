import java.util.*;

public class RandomNumber
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];

         System.out.println("First I print  two digit random values but display also one digit : ");
        for(int i=0;i<arr.length;i++)
        {
        	int no=(int)(Math.random()*100);
        	
        		arr[i]=no;
        }

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        
 
        System.out.println("\n I print  two digit random values and displays greather than 9 because it shoud print only two digit no. :");
        for(int i=0;i<arr.length;i++)
        {
        	int no=(int)(Math.random()*100);
        	  if(no>9) arr[i]=no;
        	  else i--;
        }
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));        


	}
}
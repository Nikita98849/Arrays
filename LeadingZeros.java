import java.util.*;

public class LeadingZeros
{
	public static void main(String[] args) {
		 
		 int arr[]={0,0,0,1,2,4,0,0,3,0,0};
 
         int count=0;
		 for(int i=0;i<arr.length;i++)
		 {
		 	if(arr[i]==0)
		 	{
		 		count++;
		 	}
		 	else 
		 	{
		 		break;
		 	}
		 }
		 System.out.println("Leading zeros :"+count);
	}
}
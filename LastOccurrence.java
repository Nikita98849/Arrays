import java.util.*;

public class LastOccurrence
{
	public static void main(String[] args) {
		
		int arr[]={20,40,10,10,03,6,3,5,3,1,90,76,35};

        System.out.println(Arrays.toString(arr));
        System.out.println("Enter No. ");
		int no=new Scanner(System.in).nextInt();
  
        for(int i=arr.length-1;i>=0;i--)
        {
        	if(arr[i]==no)
        	{
        		System.out.println("LastOccurrence of "+no+" this number :"+i);
        		break;
        	}
        }

	}
}
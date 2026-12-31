import java.util.*;

public class ArmstrongNumber
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner((System.in));

        int arr[]={153,29109,123,370,407,908};
		/*int arr[]=new int[100];
		for(int i=0;i<arr.length;i++) 
		{
			int no=(int)(Math.random()*1000);
			if(no>9 && no<1000)
			{
				arr[i]=no;
			} 
         }
         */
      System.out.println(Arrays.toString(arr));

         for(int ele:arr)
         {
         	if(isArmstrong(ele))
	         {
	         	System.out.print(ele+" ");
	         }
         }   
	}

	public static boolean isArmstrong(int ele)
	{
		int sum=0;
		for(int i=ele;i!=0;i/=10)
		{
			int rem=i%10;
            sum+=(rem*rem*rem);
		}

		return sum==ele;
	}
}
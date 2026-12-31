import java.util.*;
public class AvgOfArray
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
        System.out.println("Enter the length of an Array :");
		int len=sc.nextInt();
		int arr[]=new int[len],sum=0;
		double avg=0;

		for(int i=0;i<arr.length;i++)
		{
			int no=(int)(Math.random()*100);
			if(no<=100)
			{
                arr[i]=no;
                sum+=arr[i];
			}
		}
		avg=(double)sum/len;
		System.out.println(Arrays.toString(arr));
		System.out.println("Sum : "+sum+" "+" & Length is :"+len);
		System.out.println("Avg : "+ avg);
	}
}
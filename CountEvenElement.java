import java.util.*;

public class CountEvenElement
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		int count=0;
		for(int i=0;i<arr.length;i++) 
			{
				arr[i]=(int)(Math.random()*100);
			}
			
			System.out.println(Arrays.toString(arr));
			for(int ele:arr)
			{
				if(ele%2==0)
				{
					System.out.print(ele+" ");
					count++;
				}
			}
			System.out.println("Count :"+count);



	}
}
import java.util.*;

public class SecondSmallestRepeatingChar
{
	public static void main(String[] args) {
		
		String s="engineering";
		//char c[]=s.toCharArray();

		char c[]=new char[s.length()];

		for(int i=0;i<s.length();i++)
		{
			c[i]=s.charAt(i);
		}

		int max[]=SecondSmallest(c);
		System.out.println("\n\n"+(char)max[0]+" : "+max[1]);

	}
	public static int[] SecondSmallest(char arr[])
	{
		boolean trace[]=new boolean[arr.length];
         
         int min1=Integer.MAX_VALUE,min2=min1;
         
         int ele1=0,ele2=0;

		for(int i=0;i<arr.length;i++)
		{
			if(trace[i]) continue;
			int count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
                     count++;
                     trace[j]=true;
				}
			}
			System.out.println(arr[i]+" :"+count);
			if(count<min1) 
			{
				min2=min1;
                ele2=ele1;

				min1=count;
				ele1=arr[i];
			}
			if(count<min2 && count>min1)
			{
				min2=count;
				ele2=arr[i];

			}
			
		}
		return new int[]{ele2,min2};

    }
}

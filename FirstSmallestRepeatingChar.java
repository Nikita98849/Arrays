import java.util.*;

public class FirstSmallestRepeatingChar
{
	public static void main(String[] args) {
		
		String s="engineering";
		//char c[]=s.toCharArray();

		char c[]=new char[s.length()];

		for(int i=0;i<s.length();i++)
		{
			c[i]=s.charAt(i);
		}

		int max[]=FirstSmallest(c);
		System.out.println("\n\n"+(char)max[0]+" : "+max[1]);

	}

	public static int[] FirstSmallest(char arr[])
	{
		int min=Integer.MAX_VALUE;
		boolean b[]=new boolean[arr.length];
          int ele=0;
          for(int i=0;i<arr.length;i++)
          {
          	if(b[i]) continue;

          	int count=1;
          	for(int j=i+1;j<arr.length;j++)
          	{
          		if(arr[i]==arr[j])
          		{
          			count++;
          			b[j]=true;

          		}
          	}
          	System.out.println(arr[i]+" :"+count);
          	if(count<min) 
          	{
          		min=count;
          		ele=arr[i];
          	}
          	
          }
          return new int[]{ele,min};

	}
}

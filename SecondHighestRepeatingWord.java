import java.util.*;

public class SecondHighestRepeatingWord
{
	public static void main(String[] args) {
		
		String str="Java is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		String max[]=SecondHighest(s);
		System.out.println("\n\n"+max[0]+" : "+max[1]);
	}
		
	public static String[] SecondHighest(String arr[])
	{
		boolean trace[]=new boolean[arr.length];
         
         int max1=Integer.MIN_VALUE,max2=max1;
         
         String ele1="",ele2="";

		for(int i=0;i<arr.length;i++)
		{
			if(trace[i]) continue;
			int count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i].equals(arr[j]))
				{
                     count++;
                     trace[j]=true;
				}
			}
			System.out.println(arr[i]+" : "+count);
			if(count>max1) 
			{
				max2=max1;
                ele2=ele1;

				max1=count;
				ele1=arr[i];
			}
			if(count>max2 && count<max1)
			{

				max2=count;
				ele2=arr[i];

			}
			
		}
		return new String[]{ele2,max2+""};

    }
}
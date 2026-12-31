import java.util.*;

public class SecondSmallestReapeatingWord
{
	public static void main(String[] args) {
		
		String str="Java Java is is is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		String max[]=SecondSmallest(s);
		System.out.println("\n\n"+max[0]+" : "+max[1]);
	}
		
	public static String[] SecondSmallest(String arr[])
	{
		boolean trace[]=new boolean[arr.length];
         
         int min1=Integer.MAX_VALUE,min2=min1;
         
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
			if(count<min1) 
			{
				min2=min1;
                ele2=ele1;

				min1=count;
				ele1=arr[i];
			}
			else if(count<min2 && count>min1)
			{

				min2=count;
				ele2=arr[i];

			}
			
		}
		return new String[]{ele2,min2+""};

    }
}
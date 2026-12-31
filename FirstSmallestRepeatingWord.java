import java.util.*;

public class FirstSmallestRepeatingWord
{
	public static void main(String[] args) {
		
		String str="Java is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		String max[]=FirstSmallest(s);
		System.out.println("\n\n"+max[0]+" : "+max[1]);
	}
		public static String[] FirstSmallest(String arr[])
	{
		int min=Integer.MAX_VALUE;
		boolean b[]=new boolean[arr.length];
          String ele="";
          for(int i=0;i<arr.length;i++)
          {
          	if(b[i]) continue;

          	int count=1;
          	for(int j=i+1;j<arr.length;j++)
          	{
          		if(arr[i].equals(arr[j]))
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
          return new String[]{ele,min+""};

	}
}
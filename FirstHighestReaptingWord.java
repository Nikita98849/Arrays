import java.util.*;

public class FirstHighestReaptingWord
{
	public static void main(String[] args) {
		
		String str="Java is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		String max[]=FirstHighest(s);
		System.out.println("\n\n"+max[0]+" : "+max[1]);
	}
		public static String[] FirstHighest(String arr[])
	{
		int max=Integer.MIN_VALUE;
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
          	if(count>max) 
          	{
          		max=count;
          		ele=arr[i];
          	}
          	
          }
          return new String[]{ele,max+""};

	}
}
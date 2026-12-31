import java.util.*;

public class FrequencyCountChar
{
	public static void main(String[] args) {

		String s="engineering";
		//char c[]=s.toCharArray();
		
		char c[]=new char[s.length()];

		for(int i=0;i<s.length();i++)
		{
			c[i]=s.charAt(i);
		}

		System.out.println(Arrays.toString(c));
		Frequency(c);
	}

	public static void Frequency(char arr[])
	{
		boolean b[]=new boolean[arr.length];
          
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
          }
	}
}
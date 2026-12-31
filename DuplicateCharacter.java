import java.util.*;

public class DuplicateCharacter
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
		UniqueChar(c);
	}

	public static void UniqueChar(char arr[])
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
          	if(count>1) System.out.print(arr[i]+" ");

          }
	}
}
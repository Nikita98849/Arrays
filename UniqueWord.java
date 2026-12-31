import java.util.*;

public class UniqueWord
{
	public static void main(String[] args) {
		
		String str="Java is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		uniqueWord(s);
	}
	public static void uniqueWord(String s[])
	{
		boolean b[]=new boolean[s.length];

		for(int i=0;i<s.length;i++)
		{
			if(b[i]) continue;
			int count=1;
			for(int j=i+1;j<s.length;j++)
			{
				if(s[i].equals(s[j]))
				{
                    count++;
                    b[j]=true;
				}
			}
			if(count==1) System.out.println(s[i]+" ");
		}
	}
}
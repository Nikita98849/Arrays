import java.util.*;

public class FrequencyCountWord
{
	public static void main(String[] args) {
		
		String str="Java is high level programming language Java is Platform independent language Java is OOP language";
		String s[]=str.split(" ");
		System.out.println(Arrays.toString(s));

		Frequency(s);
	}
	public static void Frequency(String s[])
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
			System.out.println(s[i]+" : "+count);
		}
	}
}
import java.util.*;

public class LeetCode14
{
	public static void main(String[] args) {
		
		String str[]={"hello","helloed","heeee"};

        System.out.println(Arrays.toString(str));
		
		String s=longestCommPrefix(str);
        System.out.println(s);
        
	}
	public static String longestCommPrefix(String s[])
	{
		String sp="";
        outerloop:
		for(int i=0;i<s[0].length();i++)
		{	
			char ch=s[0].charAt(i);
			for(int j=1;j<s.length;j++)
			{         
				if( s[j].length()<=i || s[j].charAt(i)!=ch )
				{
					break outerloop;
				}	
			} 
			sp+=ch;
		}
		return sp;

	}
}
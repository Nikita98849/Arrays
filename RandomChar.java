import java.util.*;

public class RandomChar{

public static void main(String[] args) {
	
   // here crete random Characters but also crete replated characters many times

     char [] arr=new char[26];
     for(int i=0;i<arr.length;i++)
     {
     	char ch=(char)(Math.random()*100);
     	if(ch>=65 && ch<=90)
     	arr[i]=ch;

        else i--;
     }
     System.out.println(Arrays.toString(arr));
     Arrays.sort(arr);
     System.out.println(Arrays.toString(arr));

    System.out.println("\n\n-------------------------------------------------\n");


     // we overcome above problem so we first check this character is present or not if present it not store an array 

     for(int i=0;i<arr.length;i++)
     {
     	char ch=(char)(Math.random()*100);
     	if(ch>=65 && ch<=90)
     	{
     		if(!isPresent(arr,ch,i))
     		{
     			arr[i]=ch;
     		}
     		else i--;
     	}
        else i--;
     }
     System.out.println(Arrays.toString(arr));
     Arrays.sort(arr);
     System.out.println(Arrays.toString(arr));

    }
     public static boolean isPresent(char []arr,char present, int ptr)
     {
     	if(ptr==0) return false;

     	for(int i=0;i<=ptr;i++)
     	{
     		if(arr[i]==present)
     		{
     			return true;
     		}
     	}

     	return false;
     }
}
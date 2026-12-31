import java.util.*;

public class CombineTwoArrays
{
	public static void main(String[] args) {
		
		int a1[]={0,10,20,30,40};
		int a2[]={50,60,70,80,90,100};

		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));
        
		int a3[]=new int[a1.length+a2.length];

        for(int i=0,j=0;i<a3.length;i++)
        {
        	if(i<a1.length) a3[i]=a1[i];
        	else a3[i]=a2[j++];
        }

        System.out.println(Arrays.toString(a3));

	}
}
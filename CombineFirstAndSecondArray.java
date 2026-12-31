import java.util.*;

public class CombineFirstAndSecondArray
{
	public static void main(String[] args) {
		
		int a1[]={0,10,20,30,40};
		int a2[]={50,60,70,80,90,100};

		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));
        


		int a3[]=new int[a1.length+a2.length];

		int k=0;
		for(int i=0;i<a1.length;i++) a3[k++]=a1[i];
		for(int i=0;i<a2.length;i++) a3[k++]=a2[i];

		System.out.println(Arrays.toString(a3));
	}
}
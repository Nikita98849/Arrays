import java.util.*;

public class CountOddElement{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		System.out.println(Arrays.toString(arr)+"\n");
        int prod=1;
        for(int ele:arr)
        {
        	prod*=ele;
        }
        System.out.println("Prod :"+prod);

	}
}
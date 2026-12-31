import java.util.*;

public class ProdOfEle{
	public static void main(String[] args) {
		
		int arr[]=new int[5];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*10);

		System.out.println(Arrays.toString(arr)+"\n");
        int prod=1;
        for(int ele:arr)
        {
        	if(ele!=0)
        	prod*=ele;
        }
        System.out.println("Prod :"+prod);

	}
}
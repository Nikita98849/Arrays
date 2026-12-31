import java.util.*;
public class TrailingZeros
{
	public static void main(String[] args) {
		
		int arr[]={0,0,0,1,1,2,0,3,0,0,0};
		int count=0;
		for(int i=arr.length-1;i>=0;i--)
		{
			
			if(arr[i]==0)
			{
				count++;
			}
			else {
                break;
			}
		}
		System.out.println("trailing zeros :"+count);
	}
}
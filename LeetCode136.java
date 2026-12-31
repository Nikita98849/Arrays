import java.util.*;
class LeetCode136 {
	public static void main(String[] args) {
		
		int arr[]={4,1,2,1,2}; 
		System.out.println(Arrays.toString(arr));
		int n=singleNumber(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(n);
	}
    public static int singleNumber(int[] nums) {
        
        boolean b[]=new boolean[nums.length];
        for(int i=0;i<nums.length;i++)
        {
        	if(b[i]) continue;
        	for(int j=i+1;j<nums.length;j++)
        	{
        		
        	}

        }
        
	}
}
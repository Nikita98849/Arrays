import java.util.*;

class LeetCode88
{
	public static void main(String[] args) {
		
		int arr1[]={1,2,3,0,0,0};
		int m=3;
		int arr2[]={2,5,6};
		int n=3;

		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));

		 merge(arr1,m,arr2,n);
		System.out.println(Arrays.toString(arr1));

	}
	public static void merge(int nums1[],int m,int nums2[],int n)
	{
		for(int i=0,j=m;i<nums2.length;i++,j++)
		{
              nums1[j]=nums2[i];
		}
		mergeSort(nums1,0,nums1.length-1);
	}
	public static void mergeSort(int arr[],int low,int high)
	{
          if(low<high)
          {
          	int mid=low+(high-low)/2;
          	mergeSort(arr,low,mid);
          	mergeSort(arr,mid+1,high);
          	merge(arr,low,mid,high);
          }
    }
    public static void merge(int arr[],int low,int mid,int high)
    {
          	int leftLen=mid-low+1;
          	int rightLen=high-mid;

          	int left[]=new int[leftLen];
          	int right[]=new int[rightLen];

          	for(int i=0;i<leftLen;i++) left[i]=arr[low+i];
          	for(int i=0;i<rightLen;i++) right[i]=arr[mid+1+i];

          	int i=0,j=0,k=low;

          	while(i<leftLen && j<rightLen)
          	{
          		if(left[i]<=right[j]) arr[k++]=left[i++];
          		else arr[k++]=right[j++];         
          	}
          	while(i<leftLen)
          	{
          		arr[k++]=left[i++];
          	}
          	while(j<rightLen)
          	{
          		arr[k++]=right[j++];
          	}
   }
}
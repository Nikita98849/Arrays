import java.util.*;

public class ClosesToZero
{
	public static void main(String[] args) {
     
      int arr[]={-10,9,4,-1,1,7,2,-6};

       int min=arr[0];
      for(int i=0;i<arr.length;i++)
      {
          if(arr[i]>=0 && min>=0)
          {
          	 if(arr[i]<min) min=arr[i];
          }
          else if(arr[i]<0 && min<0)
          {
          	if(arr[i]>min) min=arr[i];
          }
          else if(arr[i]>=0 && min<0)
          {
          	if(arr[i]<-min) min=arr[i];
          }
          else 
          {
          	if(-arr[i]<min) min=arr[i];

          }
        
      }
      System.out.println(min);
	}
}
import java.util.*;

class LeetCode121
{
    public static void main(String[] args)
    {
      int arr[]={7,1,5,3,6,4};

      System.out.println(Arrays.toString(arr));
      int n=maxProfit(arr);
      System.out.println(n); 
    }

    public static int maxProfit(int[] prices) 
    {
        int minStock=prices[0];
        int max=0;
         for(int i=1;i<prices.length;i++)
          {
              if(prices[i]<minStock)
              {
                minStock=prices[i];
              }
              int profit=prices[i]-minStock;
              if(profit>max) max=profit;
                
          }
          return max;
    }

}

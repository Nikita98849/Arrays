import java.util.*;
class LeetCode119 
{
    public static void main(String[] args)
    {
            int rowIndex=3;
            List<List<Integer>> list=new ArrayList<List<Integer>>();

            for(int i=1;i<=rowIndex+2;i++)
            {
                ArrayList<Integer> arr1= new ArrayList<Integer>();
                for(int j=1;j<=i;j++) arr1.add(1);
                list.add(arr1);
            }
            for(int i=1;i<(rowIndex+2)-1;i++)
            {
                for(int j=0;j<list.get(i).size()-1;j++)
                {
                    list.get(i+1).set(j+1, list.get(i).get(j)+list.get(i).get(j+1));
                }
            }
            System.out.println(list.get(rowIndex));
    }
}

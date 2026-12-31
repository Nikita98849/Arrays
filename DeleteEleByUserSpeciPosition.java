import java.util.*;

public class DeleteEleByUserSpeciPosition
{
	public static void main(String[] args) {

		int a1[]={10,20,30,40,50};
		System.out.println("Enter index :");
        int index=new Scanner(System.in).nextInt();

		a1=DeleteEleAtEnd(a1,index);
		System.out.println(Arrays.toString(a1));
	}

	public static int[] DeleteEleAtEnd(int []a1,int index)
	{
		int c[]=new int[a1.length-1];

		for(int i=0;i<c.length;i++)
		{
            if(i<index) c[i]=a1[i];
            else c[i]=a1[i+1];
		}
		return c;
	}
}
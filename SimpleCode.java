import java.util.*;
class SimpleCode
{
	public static void main(String[] args) {
		int arr[]=new int[4];
		System.out.println(Arrays.toString(arr));          //Address=Base Address+(Index * Size)) ->

		Object c[]=new Object[5];
		c[0]=10;
		c[1]="Nikita";
		c[2]=2.5;
		c[3]=false;
		System.out.println(Arrays.toString(c));

		/*int a=c[0];
		System.out.println(a);      // Object cannot be converted to int
        */
	}
}
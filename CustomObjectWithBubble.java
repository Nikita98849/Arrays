import java.util.*;
class Marker
{
	String color;
	String brand;
	double price;

	Marker(String brand,String color,double price)
	{
		this.color=color;
		this.brand=brand;
		this.price=price;
	}

	public String toString()
	{
		return brand+", color :"+color+" , price :"+price;
	}
}


public class CustomObjectWithBubble
{
	public static void main(String[] args) {

		 Marker markers[]=new Marker[7];
	     markers[0]=new Marker("camlin","black",30);
	     markers[1]=new Marker("doms","blue",40);
	     markers[2]=new Marker("camlin","pink",35);
	     markers[3]=new Marker("doms","yellow",25);
	     markers[4]=new Marker("camlin","green",45);
	     markers[5]=new Marker("doms","blue",50);
	     markers[6]=new Marker("doms","black",40);


	     display(markers);
	     bubbleSortPriceDesc(markers);
	     display(markers);
	     bubbleSortcolorAsc(markers);
	     display(markers);



	}
	public static void bubbleSortcolorAsc(Marker [] markers)
	{
         int n=markers.length;
         for(int i=0;i<n-1;i++)
         {
         	for(int j=0;j<n-1-i;j++)
         	{
         		if(markers[j].color.compareTo(markers[j+1].color)>0)
         		{
         			Marker temp=markers[j];
         			markers[j]=markers[j+1];
         			markers[j+1]=temp;
         		}
         	}
         }
	}

	public static void bubbleSortPriceDesc(Marker []markers)
	{
		int n=markers.length;
         for(int i=0;i<n-1;i++)
         {
         	for(int j=0;j<n-1-i;j++)
         	{
         		if(markers[j].price<markers[j+1].price)
         		{
         			Marker temp=markers[j];
         			markers[j]=markers[j+1];
         			markers[j+1]=temp;
         		}
         	}
         }
	}

	public static void display(Marker markers[])
	{
		System.out.println();
		for(Marker ele:markers)
		{
			System.out.println(ele);
		}
		System.out.println();

	}
}
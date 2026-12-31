import java.util.*;

public class Student
{
	static int id=1211;
	String sid;
	String name;
	double cgpa;
	int yop;

	{
		this.sid=""+id++;
	}
	public Student(String name,int yop,double cgpa)
	{
           this.name=name;
           this.yop=yop;
           this.cgpa=cgpa;
	}

	public String toString()
	{
		return sid+", name :"+name+", yop "+yop+", cgpa "+cgpa;
	}
}
public class CustomDatatype
{
	public static void main(String[] args) {
		
		Student obj[]=new Student[10];
		obj[0]=new Student("Nikita",2026,9.08);
		obj[1]=new Student("Ram",2025,9.08);
		obj[2]=new Student("Rajesh",2027,9.01);
		obj[3]=new Student("Nikhil",2026,9.08);
		obj[4]=new Student("Raghav",2025,9.00);
		obj[5]=new Student("Ravindra",2026,8.00);
		obj[6]=new Student("Nilesh",2024,7.01);
		obj[7]=new Student("Pankaj",2027,8.18);
		obj[8]=new Student("Divya",2024,6.88);
		obj[9]=new Student("zoya",2028,8.08);
        

        for(Student s:obj)
        {
        	System.out.println(s);
        }

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name :");
        String nm=sc.nextLine();

        boolean b=checkName(obj,nm);
        if(b) System.out.println(nm+" is present");
        else System.out.println(nm+" is not present");
     }
     public static boolean checkName(Student arr[],String name)
     {
     	for(int i=0;i<arr.length;i++)
     	{
     		Student ele=arr[i];
     		if(ele.name.equals(name)) return true;
     	}
     	return false;
     }   
}

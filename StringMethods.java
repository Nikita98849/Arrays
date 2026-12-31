import java.util.*;

public class StringMethods
{
	public static void main(String[] args) {
		
		String str="ABCDEFGHIJK";

		System.out.println(str);
		System.out.println(str.length());
		System.out.println(str.isEmpty());
		System.out.println(str.charAt(5));
		System.out.println(str.codePointAt(0));  //ASCII VALUE
		System.out.println(str.codePointBefore(3));  //privious ASSCII value

        String s1="hello";
        String s2="HELLO";
        String s3="hello";
        
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));


        String s4="hello";
        StringBuffer sb=new StringBuffer(s4);
		System.out.println(s1.contentEquals(s3));  //true
		System.out.println(s1.equals(sb));         //false

        System.out.println(s1.equals(s2));          //false
		System.out.println(s1.equalsIgnoreCase(s2));   //true

		String str1="hello";
		String str2="hello";  //  72-72 = 0
		System.out.println(str1.compareTo(str2));

		String str3="hello";    
		String str4="hEllo";  // e(101) - E(70) = 31

		//str3=hello , str4=iello  =  str3.compareTo(str4)   o/p -> -1
		//str3=hello , str4=gello  =  str3.compareTo(str4)  o/p -> 0

		System.out.println(str3.compareTo(str4));
		System.out.println(str3.compareToIgnoreCase(str4)); 

		String str5="java is high level language";
		System.out.println(str5.startsWith("java is high"));  //java ,  ja, java is, -> true
		System.out.println(str5.endsWith("level language "));

		System.out.println(str3.indexOf('l')); //hello  -> o/p- 2
                                               //01234
		System.out.println(str3.indexOf('l',3));   //3- > start searching from index 3. //First occurrence

		System.out.println(str3.lastIndexOf('l'));  //3     -> Last occurrence

		String s="Hello Hello";
		       // 012345678910
		System.out.println(s.lastIndexOf("Hello"));   //6
		System.out.println(str3.lastIndexOf('l',1));  //-1
		System.out.println(s.lastIndexOf('o'));    //10

                 //  0123456789
		String ss = "Java is oop language";
		System.out.println(ss.substring(5));  //is oop language
		System.out.println(ss.substring(0,9));   //Java is o

		String c1="Hello ";
		String c2="world";
		System.out.println(c1.concat(c2));  //Hello world

        String w="java is OOP language ,java is High Level languge";
        System.out.println(w);
		System.out.println(w.replace('j','J'));
		System.out.println(w.replaceFirst("is","IS"));
		System.out.println(w.replaceAll("is","IS"));
		/*
		java is OOP language ,java is High Level languge
        Java is OOP language ,Java is High Level languge
		java IS OOP language ,java is High Level languge
		java IS OOP language ,java IS High Level languge
        */



    }
}
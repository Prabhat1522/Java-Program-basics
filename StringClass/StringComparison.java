import java.util.*;
public class StringComparison
{
	public static void main(String args[])
	{
		String s1="deepak";
		String s2="amit";
		System.out.println(s1.equals(s2)); //false
		String s3="deepak";
		System.out.println(s1.equals(s3)); // true
		String s4="Deepak";
		System.out.println(s1.equals(s4)); //false
		System.out.println(s1.equalsIgnoreCase(s4));
		if(s1.equals(""))
		{
			System.out.println("Name cannot be empty");
		}else{
			System.out.println("valid name");
		
		}

		String s5="a";
		String s6="A";
		System.out.println(s5.compareTo(s6));

	}

}
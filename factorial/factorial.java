/*impport java.util.Scanner;

class Factorial1
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int no=sc.nextInt();
		int fact=1;
		for(int i=1;i<=no;i++)
		{
			fact=fact*i;
		}
		System.out.println("factorial of "+no "is" +fact);
	}
}*/

import java.util.*;
class FactorialByRecursion
{
	static int fact=1;
	public static void main(String[] args)
	{
		int no=5;
		FactorialByRecursion obj=new FactorialByRecursion();
		fact=obj.calcFact(no);
		System.out.println("factorial of "+no+"is"+fact);

	}
	int calcFact(int no)
	{
		if(no==1){
			return 1;
		}
	    return no*calcFact(no-1);
	}
}
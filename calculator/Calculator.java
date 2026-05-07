/*import java.util.Scanner;
class Calculator
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter First No:");
		int no1=s.nextInt();
		System.out.println("Enter Second No:");
		int no2=s.nextInt();
		System.out.println("Select Symbol(+,-,*,/)");
		String sym=s.next();
		int res;
		switch(sym)
		{
			case "+":res=no1+no2;
			System.out.println("Addition is: "+res);
			break;
			case "-":res=no1-no2;
			System.out.println("Subtraction is: "+res);
			break;
			case "*":res=no1*no2;
			System.out.println("Multiplication is: "+res);
			break;
			case "/":res=no1/no2;
			System.out.println("Division is: "+res);
			break;
			default:
				System.out.println("Invalid symbol!!");

		}

	}
}
*/
//2nd way
import java.util.Scanner;
class Calculator
{
	public static void main(String args[])
	{
		String yn;
		do
		{
			Scanner s=new Scanner(System.in);
			System.out.println("Enter First No: ");
			int no1=s.nextInt();
			System.out.println("Enter Second No: ");
			int no2=s.nextInt();
			System.out.println("Select Symbol(+,-,*,/)");
			String sym=s.next();
			int res;
			switch(sym)
			{
				case "+":res=no1+no2;
						System.out.println("Addition is: "+res);
						break;
				case "-":res=no1-no2;
						System.out.println("Subtraction is: "+res);
						break;
				case "*":res=no1*no2;
						System.out.println("Multiplication is: "+res);
						break;
				case "/":res=no1/no2;
						System.out.println("Division is: "+res);
						break;
				default:
					System.out.println("Invalid symbol!!");

			}
			System.out.println("Do u want to continue(Press y for yes and n for No)");
			yn=s.next();
		}
		while (yn.equals("y")||yn.equals("Y"));

	}
}
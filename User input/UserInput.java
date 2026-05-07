import java.util.Scanner;
class UserInput
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your Name: ");
		String name=s.next();
		System.out.println("Enetr your Age: ");
		int age=s.nextInt();
		System.out.println("Enter your Gender: ");
		char gender=s.next().charAt(0);
		System.out.println("Enetr your phone number: ");
		long phone=s.nextLong();
		System.out.println("----------------------------------------------------");

		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Gender: "+gender);
		System.out.println("Phone number: "+phone);

	}
}
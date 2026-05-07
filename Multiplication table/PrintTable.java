import java.util.Scanner;
class PrintTable
{
	public static void main(String args[])
	{
		System.out.println("Entr the number you want to print table: ");
		Scanner sc = new Scanner(System.in);

		int no=sc.nextInt();

		for(int i=1;i<=10;i++)
		{
			System.out.println(no+ "*" +i+ "=" +(no*i));
		}
		sc.close();
	}
}
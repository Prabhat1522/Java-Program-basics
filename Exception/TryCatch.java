import java.io.FileInputStream;
class Test
{
	public static void main(String[] arg)
	{
		/*
		try
		{
			FileInputStream fis = new FileInputStream("d:/abc.txt");
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		System.out.println("heeloo");
		*/

		/*
		try
		{
			Class.forName("com.mysql.jdbc.Driver");
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		System.out.println("heeloo");
		*/
		
		System.out.println("1");
		try
		{
			System.out.println("2");
			int a=100,b=0,c;
			System.out.println("3");
			c=a/b;
			System.out.println("4");
			System.out.println(c);
			System.out.println("5");
		}
		catch (Exception e) //ArithmeticException
		{
			System.out.println("6");
			System.out.println(e);
			System.out.println("7");
			//System.out.println("you cannot divide by zero");
		}
		System.out.println("heeloo");
		
		
		/*
		int a=100,b=0,c;
		c=a/b;
		System.out.println(c);
		*/
		
		//String name=null;
		//System.out.println(name.length());


	}
}
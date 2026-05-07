/*
class Test
{
	public static void main(String[] args)
	{
		final int i=10;
		i=i+20;
		System.out.println(i);
	}
}
*/

final class Demo
{
	final void m1()
	{
		System.out.println("I am in demo class");
	}
}
class Test extends Demo
{
	void m1()
	{
		System.out.println("I am in Test class");
	}
	public static void main(String[] args)
	{
		
	}
}
class StaticDemo
{
	int i=10;
	static void display()
	{
		//show();
		//System.out.println("1");
		System.out.printl(this.i);
	}
	static void show()
	{
		System.out.println("2");
	}
	public static void main(String []arg)
	{
		display();
	}
}
class StaticBlockDemo
{
	static 
	{
		System.out.println("I am in 1st static block");
	}
	static 
	{
		System.out.println("I am in 2nd static block");
	}
	public static void main(String[] args)
	{
		System.out.println("I am in main method");
	}
	static 
	{
		System.out.println("I am in 3rd static block");
	}

}
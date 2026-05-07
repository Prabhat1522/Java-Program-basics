class InitializeObject
{
	String color;
	int age;
	/*
	void name(String c, int a)
	{
		color=c;
		age=a;
	}
	void display()
	{
		System.out.println(color+" "+age);
	}
	*/
	public static void main(String[] args)
	{
		InitializeObject buzo = new InitializeObject();
		buzo.color = "black";
		buzo.age = 10;
		System.out.println(buzo.color+" "+buzo.age);
		/*
		buzo.name("black",10);
		buzo.display();
		*/
	}
}
/* 2nd use*/
/*
class ThisDemo
{
	void display()
	{
		System.out.println("hello");
	}
	void show()
	{
		this.display(); //display();
	}
	public static void main(String[] args)
	{
		ThisDemo td=new ThisDemo();
		td.show();
	}
}
*/
/* 3rd use*/
/*
class ThisDemo
{
	ThisDemo()
	{
		this(10);
		System.out.println("no argument constructor");
	}
	ThisDemo(int a)
	{
		
		System.out.println("Parametrized constructor");
	}
	public static void main(String[] args)
	{
		ThisDemo td=new ThisDemo();
	}
}
*/
/* 4th use*/
/*
class ThisDemo
{
	void m1(ThisDemo td)
	{
		System.out.println("I m in m1 method");
	}
	void m2()
	{
		m1(this);

	}
	public static void main(String[] args)
	{
		ThisDemo td=new ThisDemo();
		td.m2();
	}
}
*/
/* 5th use*/
/*
class Test
{
	Test(ThisDemo td)
	{
		System.out.println("test class constructor");
	}

}
class ThisDemo
{
	void m1()
	{
		Test t=new Test(this);
	}
	public static void main(String[] args)
	{
		ThisDemo t=new ThisDemo();
		t.m1();
	}
}
*/
/*6th use*/
class ThisDemo
{
	ThisDemo m1()
	{
		 return this;
	}
	public static void main(String[] args)
	{
		ThisDemo t=new ThisDemo();
		t.m1();
	}
}
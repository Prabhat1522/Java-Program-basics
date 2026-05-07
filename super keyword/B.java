/* 1st use*/
/*
class A
{
	int a=10;
}
class B extends A
{
	int a=20;
	void show(int a)
	{
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(super.a);
	}
	public static void main(String[] args)
	{
		B ob=new B();
		ob.show(30);
	}
}
*/

/* 2nd use*/
/*
class A
{
	void m1()
	{
		System.out.println("I am in class A");
	}
}
class B extends A
{
	void m1()
	{
		System.out.println("I am in class B");
	}
	void show()
	{
		m1();
		super.m1();
	}
	public static void main(String[] args)
	{
		B ob=new B();
		ob.show();
	}
}
*/

/*3rd use*/

class A
{
	A()
	{
		System.out.println("I am in class A");
	}
}
class B extends A
{
	B()
	{
		super();
		System.out.println("I am in class B");
	}
	
	public static void main(String[] args)
	{
		B ob=new B();
	}
}
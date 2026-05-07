/*
class Test
{
	static int a=10;
	void m1()
	{
		//static int b=20;
	}

}
class Demo 
{
	public static void main(String[]args)
	{
		System.out.println(Test.a);
	}
}
*/
class Employee 
{
	int empid;
	String name;
	static String company = "TVF";

	Employee(int empid,String name)
	{
		this.empid=empid;
		this.name=name;
	}
	void display()
	{
		System.out.println(empid+" "+name+" "+company);
	}
	public static void main(String[] args)
	{
		Employee e1=new Employee(101,"Prabhat");
		e1.display();
		Employee e2=new Employee(102,"Archana");
		e2.display();
	}
}
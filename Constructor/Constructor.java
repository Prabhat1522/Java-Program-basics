//default constructor
/*
class Test
{
	int i;
	String s;
	public static void main(String[] args)
	{
		Test t = new Test();
		System.out.println(t.i+"' "+t.s);
	}
}
*/

//user defined constructor or no arg constructor
/*
class Test
{
	Test()
	{
		System.out.println("no arg constructor");
	}
	public static void main(String[] args)
	{
		Test t = new Test();
	}
}
*/

//Parametrized constructor
/*
class Test
{
	Test(int a)
	{
		System.out.println("Parametrized  constructor");
	}
	public static void main(String[] args)
	{
		Test t = new Test(10);
	}
}
*/
//Example
class Employee
{
	String name;
	int emp_id;

	Employee(String name, int emp_id)
	{
		this.name=name;
		this.emp_id=emp_id;
	}
	public static void main(String[] args)
	{
		Employee e1 = new Employee("shelly",101);
		Employee e2 = new Employee("prabhat",102);
		System.out.println("Employee 1 : "+e1.name+" "+e1.emp_id);
		System.out.println("Employee 2 : "+e2.name+" "+e2.emp_id);
	}
}
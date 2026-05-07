class Test
{
	int i;
	void setValue(int i)
	{
		this.i=i;
	}
	void show()
	{
		System.out.println(i);
	}
}
class Xyz
{
	public static void main(String[] arg)
	{
		Test t=new Test();
		t.setValue(100);
		t.show();
	}
}
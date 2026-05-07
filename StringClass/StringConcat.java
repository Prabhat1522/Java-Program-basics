public class StringConcat
{
	public static void main(String args[])
	{
		String s1="deepak";
		String s2=" java";
		System.out.println(s1+s2);
		System.out.println(s1+10);
		System.out.println(s1+10+20);
		System.out.println(10+s1+20);
		System.out.println(10+20+s1);
		System.out.println(s1+20/10);
		System.out.println(s1+20*10);
		//System.out.println(s1+10-20); //error

		System.out.println(s1.concat(s2));
		System.out.println(String.join("zzzzz",s1,s2));

		String s="this id demo";
		System.out.println(s.subSequence(3,9));
		System.out.println(s.substring(3));
		System.out.println(s.substring(3,11));
		//System.out.println(s.substring(3,-1)); //Exception throw
		System.out.println(s.substring(0,0));
	}

}
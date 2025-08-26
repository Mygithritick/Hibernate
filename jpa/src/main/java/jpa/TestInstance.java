package jpa;

public class TestInstance {
	public static void main(String args[])
	{
	Object o=new Student(1,"abc","xyz");
	if(o instanceof Student s)
	{
		System.out.println(s.getName());
	}
	

}}

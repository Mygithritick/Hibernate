package jpa;

public class Demo  {
	public static void main(String args[])
	{
		//there is a inbuilt class called->Class present in java.lang package
		//this class is a generic class
		//we cannot use constructor of Class to create class object because Constructor is private
		Integer a=80;
		Class c=a.getClass();
		c=new Student().getClass();
		c=Student.class;
		
	}

}

package TestHibernateConfig;
import TestHibernateConfig.repository.EmployeeRepository;

public class Driver {
	public static EmployeeRepository er=new EmployeeRepository();
	public static void main(String args[])
	{
		System.out.println("hi");
		er.save();
		System.out.println("Success");
	}
	

}

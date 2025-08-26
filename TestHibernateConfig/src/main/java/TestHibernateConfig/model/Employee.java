package TestHibernateConfig.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee_details")
public class Employee {
    @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="abc")
    @SequenceGenerator(name="abc",initialValue=100)
    @Id
    @Column(name = "emp_id")
    private int empId;
    @Column(name = "emp_name")
    private String name;
    
    @Column(name = "salary")
    private double salary;
    
    // Default constructor (mandatory for Hibernate)
    public Employee() {}

    // Constructor
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getters and setters
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString for debugging
    @Override
    public String toString() {
        return "Employee [empId=" + empId + ", name=" + name + ", salary=" + salary + "]";
    }
}

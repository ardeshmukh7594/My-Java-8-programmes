import java.util.Arrays;
import java.util.List;

public class Test2 {		//I want to double the salary of each employee. Then i want to double it only for mumbai employees.

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "john1", "pune", 120000);
		Employee e2 = new Employee(2, "john2", "pune", 50000);
		Employee e3 = new Employee(3, "john1", "mumbai", 400000);
		Employee e4 = new Employee(4, "john4", "pune", 30000);
		Employee e5 = new Employee(4, "john6", "delhi", 40000);
		
		List<Employee> l = Arrays.asList(e1,e2,e3, e4,e5);

//We will see first in Core Java that how to solve this:-
	
		//Doubling the salary of each employee:-
		
//		for (Employee e : l)
//		{
//			e.setSalary(e.getSalary()*2);	// pehele humko existing salary ko set krna hai with the help of 'e.setSalary()' aur 
//										// usko fir double krna hai, but humko existing salary kaha se milegi ?, just by taking 
//								// 'e.getSalary()'. And this getSalary ko hi 2 se multiply krdo.
//		}
////		System.out.println(l);
//		for(Employee e:l)
//			System.out.println(e);
		
		
		//Doubling it only for mumbai employees(comment above condition):-
		
		for (Employee e : l)
		{
			if(e.getAddress().equals("mumbai"))
			{
				e.setSalary(e.getSalary()*2);
			}
		}
		System.out.println(l);
		
		
	}
}


class Employee1
{
	private int id;
	private String name;
	private String address;
	private int salary;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
	public Employee1(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee1 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}
	
}

//How to solve by Java 8, see next class Text3.
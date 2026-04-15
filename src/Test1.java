import java.util.Arrays;
import java.util.List;

public class Test1 {		// I want employee from pune & whose salary is more than 45000.

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "john1", "pune", 120000);
		Employee e2 = new Employee(2, "john2", "pune", 50000);
		Employee e3 = new Employee(3, "john1", "mumbai", 400000);
		Employee e4 = new Employee(4, "john4", "pune", 30000);
		Employee e5 = new Employee(4, "john6", "delhi", 40000);
		
		List<Employee> l = Arrays.asList(e1,e2,e3, e4,e5);
		
		List<Employee>le =	l.stream().filter(e -> e.getAddress().equals("pune")).filter(e -> e.getSalary() > 45000).toList();

			System.out.println(le);		
//				OR		
		for(Employee e:le)
				System.out.println(e);
			
	}
}


class Employee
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
	
	
	public Employee(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}

}


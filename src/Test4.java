import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Test4 {		// Continued from class Test3. I want to double the salary of mumbai employees. Then kitne mumbai 
						// ke employees hai jinki salary 100000 se jyada hai.
							

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "john1", "pune", 120000);
		Employee e2 = new Employee(2, "john2", "mumbai", 50000);
		Employee e3 = new Employee(3, "john1", "mumbai", 400000);
		Employee e4 = new Employee(4, "john4", "mumbai", 30000);
		Employee e5 = new Employee(4, "john6", "delhi", 40000);
		
		List<Employee> l = Arrays.asList(e1,e2,e3, e4,e5);

					
					
				List<Employee> ll =	l.stream().map(t -> {
					if(t.getAddress().equals("mumbai"))
					{
						t.setSalary(t.getSalary()*2);
					}
					return t;
				}).filter(e -> e.getAddress().equals("mumbai")).filter(e -> e.getSalary() > 100000).toList();	// firstly we doubled the salary of only 
																											    // mumbai employees, but with it other 
															// employees also got printed. Now we want only employees of mumbai to be get printed, then we 
															// used " filter(e -> e.getAddress().equals("mumbai")) ", then we want only those mumbai empl. 
															// having salary more than 100000, then we again used filter. You can count this employee by 
															// using 'count()' in place of 'toList()' & it will give return type as 'long ll'.
				System.out.println(ll);
	}
}


//class MyFunction implements Function<Employee, Employee>
//{
//
//	@Override
//	public Employee apply(Employee t) {
//		if(t.getAddress().equals("mumbai"))		// if getAddress is equal to mumbai, then only we will enter inside the loop and 
//											// we will double the salary of mumbai employee, then we will return t. If getAddress 
//											// is not equal to mumbai, then we will directly return t, means employees of other 
//											// address will get return.
//			{
//			   t.setSalary(t.getSalary()*2);
//			}
//		return t;
//	}
//	
//}


class Employee3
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
	
	
	public Employee3(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee3 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}
	
}


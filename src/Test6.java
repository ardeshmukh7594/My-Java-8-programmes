import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Test6 {		// Copied same class Test5. Now after doubling the salary only of mumbai employees, I want which 
							// employee(only from mumbai) has 2nd or 3rd highest salary.
						
							

	public static void main(String[] args) {
		
		Employee5 e1 = new Employee5(1, "john1", "pune", 120000);
		Employee5 e2 = new Employee5(2, "john2", "mumbai", 50000);
		Employee5 e3 = new Employee5(3, "john1", "mumbai", 400000);
		Employee5 e4 = new Employee5(4, "john4", "mumbai", 30000);
		Employee5 e5 = new Employee5(4, "john6", "delhi", 40000);
		
		List<Employee5> l = Arrays.asList(e1,e2,e3, e4,e5);
		
		
		
	//With Lambda:-
		
//		Comparator<Employee5> c = (o1, o2) -> o2.getSalary() - o1.getSalary();
		Optional<Employee5> ll = l.stream().filter(e -> e.getAddress().equals("mumbai")).map(e -> { e.setSalary(e.getSalary()*2);
								 return e;}).sorted((o1, o2) -> o2.getSalary() - o1.getSalary()).skip(1).findFirst();
								// we only done that, we add skip() op. and in it write how many elements u want to skip from 
								// start. Then add findFirst(), it will print only first element of non-skipped elements. For eg. 
								// if we skipped 1st elem. ie. highest elem. then we will only get 2nd highest elem. as output.						
		System.out.println(ll);
	}
}


class Employee5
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
	
	
	public Employee5(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee5 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}
	
}

//limit():- when u want only top 1 or 2 or 3, so on like elements to be printed then use this.
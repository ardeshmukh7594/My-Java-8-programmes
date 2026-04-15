import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Test3 {		// Continued from class Test2. I want to double the salary of mumbai employees. 
							

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "john1", "pune", 120000);
		Employee e2 = new Employee(2, "john2", "pune", 50000);
		Employee e3 = new Employee(3, "john1", "mumbai", 400000);
		Employee e4 = new Employee(4, "john4", "pune", 30000);
		Employee e5 = new Employee(4, "john6", "delhi", 40000);
		
		List<Employee> l = Arrays.asList(e1,e2,e3, e4,e5);

//Now we will solve by Java 8 (firstly without Lambda, then with Lambda):-
	
	//-------------------------------------------------------------------	
//		Function<Employee, Employee> f = new MyFunction();
//		
//		List<Employee> ll =	l.stream().map(f).toList();
//		System.out.println(ll);
	//-------------------------------------------------------------------
		//With Lambda:-
		
//			Function<Employee, Employee> f =  t -> {
//					if(t.getAddress().equals("mumbai"))
//						{
//							t.setSalary(t.getSalary()*2);
//						}
//						return t;
//					};
//			List<Employee> ll =	l.stream().map(f).toList();
					
				List<Employee> ll =	l.stream().map(t -> {	//we put whole value of 'f' in map() here and commented above lines.
					if(t.getAddress().equals("mumbai"))
					{
						t.setSalary(t.getSalary()*2);
					}
					return t;
				})
				.toList();
				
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


class Employee2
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
	
	
	public Employee2(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee2 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}
	
}


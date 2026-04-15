import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Test5 {		// Copied same class Test4. Now after doubling the salary only of mumbai employees, I want which 
							// employee(only from mumbai) has highest salary.
						
							

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "john1", "pune", 120000);
		Employee e2 = new Employee(2, "john2", "mumbai", 50000);
		Employee e3 = new Employee(3, "john1", "mumbai", 400000);
		Employee e4 = new Employee(4, "john4", "mumbai", 30000);
		Employee e5 = new Employee(4, "john6", "delhi", 40000);
		
		List<Employee> l = Arrays.asList(e1,e2,e3, e4,e5);
		
	//--------------------------------------------------------------------------------------------------------------------------------------------------------
	//Without Lambda:-
		
//		Comparator<Employee> c = new MyComparator();
//
//		Optional<Employee> ll = l.stream().filter(e -> e.getAddress().equals("mumbai")).map(e -> { e.setSalary(e.getSalary()*2);return e;}).sorted(c).findFirst();
//		
//		System.out.println(ll.get());
	//--------------------------------------------------------------------------------------------------------------------------------------------------------	
		
	//With Lambda:-
		
//		Comparator<Employee> c = (o1, o2) -> o2.getSalary() - o1.getSalary();
		Optional<Employee> ll = l.stream().filter(e -> e.getAddress().equals("mumbai")).map(e -> 
								{ e.setSalary(e.getSalary()*2);
								return e;
								})
								.sorted((o1, o2) -> o2.getSalary() - o1.getSalary())
								.findFirst();
														// What we done here is, firstly we filter mumbai wale employees, then 
										// with the help of map() we doubled there salary, then with the help of sorted() we 
										// arranged employees salary wise in descending order, then with help of findFirst() we 
										// selected only first wala employee & that employee will have highest salary.
		System.out.println(ll.get());
	}
}


//class MyComparator implements Comparator<Employee>
//{
//
//	@Override
//	public int compare(Employee o1, Employee o2) {
//	
//		return o2.getSalary() - o1.getSalary();		// actually it is o1-o2 for ascending, but to bring sorting in descending 
//													// order we took o2-o1, because we have 'findFirst()' method (not findLast())
//													// thats why we use o2-o1.
//	}
//	
//}



//class MyFunction implements Function<Employee, Employee>
//{
//
//	@Override
//	public Employee apply(Employee t) {
//		if(t.getAddress().equals("mumbai"))		
//			{
//			   t.setSalary(t.getSalary()*2);
//			}
//		return t;
//	}
//	
//}


class Employee4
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
	
	
	public Employee4(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee4 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}
	
}


import java.util.Arrays;  
import java.util.Comparator;
import java.util.List;

public class Test {						// from string remove such names having length/size less than 3, then convert them to 
										// uppercase, then sort.

	public static void main(String[] args) {
		
		
		
		List<String> l = Arrays.asList("john cena", "bob marley", "john wick", "sam altman", "john albert", "jj", "xy");
		

//Removing such names having length/size less than 3:-
		List<String> fl = l.stream().filter(name -> name.length() > 3).toList();
			System.out.println(fl);
			
//Converting into uppercase:-
		List<String> fll = l.stream().filter(t -> t.length() > 3).map(name -> name.toUpperCase()).toList(); // in place of 't' & 
																											// 'name' u can put 
																	// anything u want, or u can put same variables in both op..
			System.out.println(fll);
			
//Now i want to sort them ie. arrange them in alphabetical order:-
	List<String> flll = l.stream().filter(name -> name.length() > 3).map(name -> name.toUpperCase()).sorted().toList(); // here 
																										// for sorted op. we not 
															// use Comparartor interface becoz it was of no use here, how u can 
								// comapare one word with another, and also for normal programs there is no use of comparator, 
				// it is used for Custom objects programs while comparing salary, rank, etc.. Here just we sorted String in 
				// alphabetical order.
		System.out.println(flll);
		
//do sorting in descending alphabetical order:-
		List<String> flllll = l.stream().filter(e -> e.length() > 3).map(name -> name.toUpperCase()).sorted(Comparator.reverseOrder()).toList(); 
			System.out.println(flllll);					//u will get output with bracket in the form of list.
			flllll.forEach(System.out::println);		//u will get output without bracket.
			
		List<String> f1 = l.stream().filter(t -> t.equals("john cena")).toList();
		System.out.println(f1);					//u will get output with bracket in the form of list.
		f1.forEach(System.out::println); 		//u will get output without bracket.
		
	}
}


//------------------------------------------------------------------------------------------------------------------------
//Note: Just for understanding purpose i wrote this, it was not taught in class. We will see what forEach() and System.out::println will do.

//import java.util.Arrays;
//
//import java.util.List;
//
//public class Test {
//	
//	public static void main(String[] args) {
//		
//		--------------------------------------------------------
//
//		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
//
//		list.stream()
//		    .filter(x -> x > 2)     // Intermediate operation
//		    .map(x -> x * 2)        // Intermediate op.
//		    .sorted()               // Intermediate op.
//		    .forEach(System.out::println); // Terminal op. 

//		Output:-  6
//				  8
//				  10
//		--------------------------------------------------------
//								OR
//		--------------------------------------------------------
//
//		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
//
//		List<Integer> list1 = list.stream()
//		   						  .filter(x -> x > 2)     // Intermediate operation
//		    					  .map(x -> x * 2)        // Intermediate op.
//		   						  .sorted()               // Intermediate op.
//		    					  .toList; 				  // Terminal op.
//
//		System.out.println(list1);
//
//		Output:- [6,8,10]
//		-----------------------------------------------------------
//	}
//}




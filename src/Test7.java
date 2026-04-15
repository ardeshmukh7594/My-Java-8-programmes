//Find 2nd hihest Salary.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test7 {

public static void main(String[] args) {
		
		
		
		List<Integer> l = Arrays.asList(1000, 500, 300000, 200, 500, 100000);
		
		Integer l1= l.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
		System.out.println(l1);
}}

package com.java.eight;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPIAllExamples {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("apple", "banana", "cherry");
		Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3));
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "A");
		map.put(2, "B");
		map.put(3, "C");
		
		// List Stream
		Stream<String> listStream = list.stream();
		// Set Stream
		Stream<Integer> setStream = set.stream();
		
		Stream<Integer> keyStream = map.keySet().stream();
		Stream<String> valueStream = map.values().stream();
		Stream<Map.Entry<Integer, String>> entryStream = map.entrySet().stream();
		
		String[] arr = {"x", "y", "z"};
		Stream<String> arrayStream = Arrays.stream(arr);
		
		List<String> fruits = Arrays.asList("apple", "banana", "cherry", "avocado");
//		3. Intermediate Operations These return another Stream.  filter(Predicate)
		
		List<String> aFruits = fruits.stream()
			    .filter(f -> f.startsWith("a"))
			    .collect(Collectors.toList());
		System.out.println(aFruits); // [apple, avocado]
		List<String> names = Arrays.asList("alice", "bob", "charlie");
		//map(Function)
		
		List<String> upper = names.stream().map(x-> x.toUpperCase()).collect(Collectors.toList());
		System.out.println("UPPER "+upper);
		
		List<String> names1 = Arrays.asList("alice", "bob", "charlie");
		List<String> upper1 = names.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println("UPPER1 "+upper1); // [ALICE, BOB, CHARLIE]

		List<List<String>> nested = Arrays.asList(
			    Arrays.asList("naniii", "banu"),
			    Arrays.asList("chiru", "durga")
			);
		// Using flatMap to flatten the structure
		List<String> flat = nested.stream()
		    .flatMap(List::stream).map(String::toUpperCase)
		    .collect(Collectors.toList());
		System.out.println(flat); // [NANIII, BANU, CHIRU, DURGA]
		//distinct()
		List<Integer> nums = Arrays.asList(1, 2, 2, 3, 3, 3);
		List<Integer> resnums = nums.stream().distinct().collect(Collectors.toList());
		System.out.println("resnums >>> "+resnums);
		//sorted()
		
		List<String> sortedList =Arrays.asList("ram","prasad","arun","beam").stream().sorted().collect(Collectors.toList());
		System.out.println(" sortedList  "+ sortedList );
		//limit() and skip()
		
		List<Integer> limit = Arrays.asList(2, 5, 3, 4, 5).stream().limit(2).collect(Collectors.toList());
		List<Integer> sKip = Arrays.asList(2, 5, 3, 4, 5).stream().skip(3).collect(Collectors.toList());
		System.out.println("LIMIT >>> "+limit);
		System.out.println("sKip >>> "+sKip);
		//4. Terminal Operations These terminate the stream and produce a result.
		List<String> fruitss = Arrays.asList("apple", "banana", "cherry");
		
		fruitss.stream().forEach(System.out::println);
		
		List<String> fruitsss = Arrays.asList("apple", "apple", "banana", "cherry");

		List<String> result = fruitsss.stream()
		    .filter(f -> f.length() > 3)
		    .collect(Collectors.toList());
		System.out.println("result  >>> "+result );
		Set<String> setResult = new HashSet<>(result);
		System.out.println("setResult  >>> "+setResult );
		// toMap() with Map
		Map<Integer, String> map1 = Stream.of("a", "b", "c")
			    .collect(Collectors.toMap(String::hashCode, s -> s));
		System.out.println(map1);
		//reduce()
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
		int sum = numbers.stream().reduce(0, Integer::sum);
		System.out.println(sum); // 10	
		//count(), min(), max()
		List<Integer> numberss = Arrays.asList(4, 1, 7, 3);
		long count = numberss.stream().count();           // 4
		int min = numberss.stream().min(Integer::compare).get(); // 1
		int max = numberss.stream().max(Integer::compare).get(); // 7
		System.out.println(count+"================"+min+"============"+max);
		//5. Working with Maps (Advanced)
		
		Map<Integer, String> map2 = Map.of(1, "apple", 2, "banana", 3, "cherry");
		Map<Integer, String> filtered = map2.entrySet().stream().filter(e -> e.getValue().startsWith("b")).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		System.out.println("FILTERED ::: "+filtered); // {2=banana}
		
		//6. Parallel Streams
		List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5);
		int sum1 = numbers1.parallelStream().reduce(0, Integer::sum);
		System.out.println("================"+sum1);
		//7. Grouping and Partitioning
		List<String> items = Arrays.asList("apple", "banana", "apple", "cherry", "banana");
		Map<String, Long> counts = items.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("======================"+counts);
		
		List<Integer> numbers4 = Arrays.asList(1, 2, 3, 4, 5, 6);
		Map<Boolean, List<Integer>> partitioned = numbers4.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
		System.out.println(partitioned);
		List<Integer> numbers5 = Arrays.asList(1, 2, 3, 4, 5, 6);
		Map<Boolean, List<Integer>> partitioned1 = numbers5.stream().collect(Collectors.partitioningBy(n -> n % 2 != 0));
		System.out.println("partitioned1>> "+partitioned1);
		//8. Summary Statistics
		List<Integer> nums6 = Arrays.asList(1, 2, 3, 4, 5);
//8. Summary Statistics
		IntSummaryStatistics stats = nums.stream()
		    .mapToInt(Integer::intValue)
		    .summaryStatistics();

		System.out.println("Max: " + stats.getMax());   // 5
		System.out.println("Min: " + stats.getMin());   // 1
		System.out.println("Sum: " + stats.getSum());   // 15
		System.out.println("Avg: " + stats.getAverage());// 3.0
		
		List<String> list5 = Arrays.asList("a,b,c", "d,e");

		// Using map:
		Stream<String[]> mapResult5 = list.stream().map(s -> s.split(","));
		// Stream of String arrays → Stream<String[]>
		
		System.out.println("--------------"+mapResult5);

		// Using flatMap:
		Stream<String> flatMapResult5 = list.stream().flatMap(s -> Arrays.stream(s.split(",")));
		System.out.println("--------------"+flatMapResult5);
		// Flattened Stream<String>
		// {false=[1, 3, 5], true=[2, 4, 6]}
		// map
		List<String[]> mapOutput = list.stream()
		    .map(s -> s.split(","))
		    .collect(Collectors.toList());

		// flatMap
		List<String> flatMapOutput = list.stream()
		    .flatMap(s -> Arrays.stream(s.split(",")))
		    .collect(Collectors.toList());
		System.out.println(flatMapOutput); // [a, b, c, d, e]
		//1.Filtering: Given a list of integers, use a stream to filter and collect only the even numbers.
		
		List<Integer> resultInt = List.of(2,8,5,6,9,4,1,2,45,15,9,13,31).stream().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println("RESULTINT : "+resultInt);
		
		//Mapping: Given a list of strings, use a stream to convert each string to uppercase and collect them into a new list.
		
		List<String> resultString=List.of("raj","create","update","delete","insert","select","put","get","set","list").stream()
				.map(String::toUpperCase).collect(Collectors.toList());
		System.out.println("resultString>>> "+resultString);
		// Iteration: Use a stream with forEach() to print each element of a list of Person objects.
		
//	 List<Persion> lpersion =	List.of(new Persion(1001,"raj","m", "132456"),new Persion(1002,"insert","m", "789")
//				,new Persion(1003,"delete","F", "6554"),new Persion(1004,"update","m", "3546")).stream().collect(Collectors.toList());
	 List.of(new Persion(1001,"raj","m", "132456"),new Persion(1002,"insert","m", "789")
				,new Persion(1003,"delete","F", "6554"),new Persion(1004,"update","m", "3546")).stream().forEach(x->System.out.println(x.getId()));
	 
//	 lpersion.forEach(x->System.out.println(x.getId()));
//	4 Sorting: Given a list of strings, use a stream to sort them in alphabetical order and collect the result.
 List<String> llphaorder= List.of("insert","update","delete","select","create").stream().sorted(Comparator.comparing(x->x.toString())).collect(Collectors.toList());
 System.out.println("llphaorder "+llphaorder);
//5 Finding: Find the first element in a list of numbers that is greater than 10. How would you handle the case where no such element exists? (Hint: Optional).
     Optional<Integer> firstElement =List.of(12,34,1,5,16,74,56,6,66).stream().sorted(Comparator.comparing(y->y)).filter(x->x<10).findFirst();
     int resultint=firstElement.orElse(-1);
     System.out.println("firstElement >"+resultint);
     
     List<Integer> numbers6 = List.of(12, 34, 1, 5, 16, 74, 56, 6, 66);

     Optional<Integer> firstSortedFilteredElement = numbers6.stream()
                                                            .sorted() // Sorts the entire stream in natural order
                                                            .filter(x -> x > 10) // Filters the sorted stream
                                                            .findFirst(); // Gets the first matching element

     // Print the result from the Optional
     firstSortedFilteredElement.ifPresent(value -> System.out.println("The first sorted element > 10 is: " + value));
     
    //6. Filtering & Mapping: Given a list of Product objects (each with a name and price), use a stream to find all products with a price greater than $50 and then collect their names into a new list.
                       
                         List<String> lnames= List.of(new Product(101,"create",40),new Product(102,"delete",60),new Product(103,"Insert",70),
                        		 new Product(104,"update",20)).stream().filter(x->x.getpPrice()>50).map(x->x.getpName()).collect(Collectors.toList());
                         System.out.println(" lnames "+lnames);
                         
                         
    //7.Mapping & Summing: Given a list of integers, use a stream to double each number and then calculate the sum of the doubled numbers. 
                         
                         
          Integer sumOfgivenNumbers = List.of(15,10,20,25,30,35,40).stream().map(x->x*2).collect(Collectors.summingInt(Integer::intValue));   
           
          System.out.println("sumOfgivenNumbers ::: "+sumOfgivenNumbers);
           int sumOfgivenNumbers1 = List.of(15,10,20,25,30,35,40).stream().mapToInt(x->x*2).sum();    
           System.out.println("sumOfgivenNumbers ::: "+sumOfgivenNumbers1);
           
       //8.    Distinct: Given a list with duplicate strings, use a stream to get a list of unique strings.
           
           List<String> disStrList = List.of("create","delete","create","update","update","delete","insert").stream().distinct().collect(Collectors.toList());
           System.out.println("DISSTRLIST  "+disStrList);
         //9.    Limiting: Given a large list of numbers, use a stream to get the first 5 numbers that are greater than 100.
           
           List<Integer> intlistt=List.of(15,155,18,122,620,54,908,202,15,142,666,412,351,12)
        		   .stream().sorted().filter(x->x>100).limit(5).collect(Collectors.toList());
           System.out.println("intlistt :: "+intlistt);
         //10. Skipping: Given a list of names, use a stream to skip the first two names and then print the rest.
         List<Integer> skipList = List.of(1,5,45,2,9,3,8,25).stream().skip(2).collect(Collectors.toList());
         System.out.println("skipList :"+skipList);
         
//         Terminal Stream Operations
         //         These questions focus on the final actions that consume the stream.

         //   Reduction: Use reduce() to find the longest string in a list of strings.
         
         List<String> words = List.of("apple", "banana", "kiwi", "grapefruit", "cherry");
         Optional<String> longestWord = words.stream()
                                             .reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2);

         longestWord.ifPresent(System.out::println);
         List<String> words1 = List.of("apple", "banana", "kiwi", "grapefruit", "cherry");

         Optional<String> longestWord1 = words1.stream()
                                             .max(Comparator.comparingInt(String::length));

         // Use ifPresent() to print the result if it exists
         longestWord1.ifPresent(System.out::println);
         // Output: grapefruit
         
         
         // Collecting: Given a list of Employee objects, use a stream to group them by department and count the number of employees in each department, resulting in a Map<String, Long>.
         
         Map<Integer,Long> mapemp=List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
        		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
        		 .stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
         	System.out.println("===================="+mapemp);
         // Matching: Use anyMatch(), allMatch(), and noneMatch() to check if a list of numbers contains at least one negative number, if all numbers are positive, or if none of the numbers are even.


         	List<Integer> numbers7 = List.of(1, 3, 5, 7, 9);
         	boolean noneEven = numbers7.stream().noneMatch(n -> n % 2 == 0);

         	System.out.println("None of the numbers are even: " + noneEven);
         	// Output: None of the numbers are even: true
         	
         // Finding Max/Min: Find the employee with the highest salary from a list of Employee objects.
         	  Optional<Employee> mapMax=List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
             		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
             		 .stream().max(Comparator.comparing(Employee::getSalary));
         	  
         	  System.out.println("mapMax >>> "+mapMax.get().getEmpName()+"========="+mapMax.get().getSalary());

       Optional<Employee> minsal = List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
         		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
        		 .stream().collect(Collectors.minBy(Comparator.comparing(Employee::getSalary)));
       System.out.println("minsal :::"+minsal.get().getSalary());
       System.out.println("====================================================================================");
      // --1. Filter Even Numbers
       List<Integer> fEvennos= List.of(3,5,7,9,12,13,14,18,28,34).stream().filter(x->x%2==0).
    		   collect(Collectors.toList());
       System.out.println("fEvennos "+fEvennos);
       
      //2. Convert List<String> to Uppercase
       List<String> upStrings= List.of("create","select","update","delete","insert").stream().map(x->x.toUpperCase()).
    		   collect(Collectors.toList());
       System.out.println("upStrings "+upStrings);
       
       //3. Remove Duplicates from List
       List<Integer> removeDuplicateNos= List.of(3,5,7,9,12,13,14,4,3,12,13,18,28,34).stream().
    		   distinct().collect(Collectors.toList());
       System.out.println("removeDuplicateNos "+removeDuplicateNos);
       Set<Integer> removeDuplicateNos1= List.of(3,5,7,9,12,13,14,4,3,12,13,18,28,34).stream().
    		   collect(Collectors.toSet());
       System.out.println("removeDuplicateNos1 "+removeDuplicateNos1);

       //4. Sort a List in Reverse Order
       List<String> namess = Arrays.asList("banana", "apple", "cherry").stream().
    		   sorted(Comparator.comparing(String::toString)).collect(Collectors.toList());
       System.out.println("sorted "+namess);
    
       //5. Count Elements Greater Than X
       Long tcount = Arrays.asList(10, 20, 30, 40, 50)
    		   .stream().filter(s->s>25).count();
       System.out.println("========="+tcount );
       //INTERMEDIATE: Grouping, Mapping, Collecting
       //6. Group by String Length
       List<String> gBystrLength= Arrays.asList("banana", "apple", "cherry","insert","delete");
       Map<Object, List<String>> str = gBystrLength.stream().collect(Collectors.groupingBy(s->s.length()));
    		System.out.println("str  "+str );   
    		   
      // 7. Find the Longest String
    		List<String> largeststrLength= Arrays.asList("banana", "apple", "cherry","insert","deletech");
    		Optional<String> len=largeststrLength.stream().max(Comparator.comparing(String::length));
    		System.out.println("len max :"+len);
       //8. Convert List<String> to Map<String, Integer>
    		Map<String, Integer> cMap = Arrays.asList("banana", "apple", "cherry","insert","deletech").stream().
    				collect(Collectors.toMap(String::toString, String::length));
    		System.out.println("cMap "+cMap);
       //9. FlatMap: Flatten List<List<String>>
    		List<List<String>> fnested = Arrays.asList(
    			    Arrays.asList("a", "b"),
    			    Arrays.asList("c", "d")
    			);
    		List<String> flattened = fnested.stream()
    	            .flatMap(List::stream)
    	            .collect(Collectors.toList());
    		System.out.println("Flattened List: " + flattened);
    		
       //10. Partition List of Integers into Even/Odd
    		
    		List<Integer> nums1 = List.of(15, 12, 3, 59, 19, 45, 2, 8, 48, 25);

            Map<Boolean, List<Integer>> evenOdd = nums1.stream()
                    .collect(Collectors.partitioningBy(n -> n % 2 == 0));

            System.out.println("Even numbers: " + evenOdd.get(true));
            System.out.println("Odd numbers: " + evenOdd.get(false));
    		
    		Map<String, List<Integer>> evenodd = List.of(15,12,3,59,19,45,2,8,48,25).stream().
    				collect(Collectors.groupingBy(x->x%2==0?"Even":"odd"));
    		System.out.println("evenodd "+evenodd);
    		
       //ADVANCED: Working with Map, Custom Objects
       //11. Iterate over a Map using Streams
    		
    		Map.of(101,"insert",102,"delete",103,"update",104,"create").entrySet().stream().forEach(x->System.out.println(x.getKey()+"======="+x.getValue()));
    		
       //12. Sort a Map by Value
    		

    		
    	Map<Integer,String> resval=	Map.of(101,"insert",102,"delete",103,"update",104,"create").entrySet().stream()
    		.sorted(Comparator.comparing(Map.Entry::getValue)).
			collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,
					(oldValue, newValue) -> oldValue, 
		            LinkedHashMap::new));
    		
       System.out.println("resval ::: "+resval);
    		
       List<Integer> duplicateElements = List.of(12,15,14,18,12,27,15);
    		   
       Set<Integer> seen = new HashSet<>();
       Set<Integer> duplicates = duplicateElements.stream()
               .filter(n -> !seen.add(n)) // add() returns false if already present
               .collect(Collectors.toSet());
       
       Map<Integer, Long> frequencyMap = duplicateElements.stream()
    	        .collect(Collectors.groupingBy(n -> n, Collectors.counting()));

       System.out.println("FREQUENCYMAP: " +frequencyMap); 
       System.out.println("DUPLICATES: " + duplicates); 
       
       //13. Find Duplicate Elements in a List
       
       //14. Sum of Salaries (List<Employee>)
       
       int sumOfSalarys = List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
       		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
      		 .stream().collect(Collectors.summingInt(Employee::getSalary));
       System.out.println("SUMOFSALARYS "+sumOfSalarys);
       
       
       //15. Group Employees by Department
      Map<Integer, List<Employee>> resultGroup = List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
         		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
        		 .stream().collect(Collectors.groupingBy(Employee::getDept));
      System.out.println("=================="+resultGroup);
       
       //✅ CHALLENGING QUESTIONS
       //16. Find Top 3 Highest Salaries
      
      Map<String, Integer> resultRange3 = List.of(new Employee(1001,"create", 101,10000),new Employee(1002,"update", 101,20000),new Employee(1003,"delete", 102,40000),new Employee(1004,"select", 102,50000),
      		 new Employee(1005,"insert", 103,60000),new Employee(1006,"put", 102,70000),new Employee(1007,"push", 101,80000),new Employee(1008,"draft", 101,90000))
     		 .stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).collect(Collectors.toMap(Employee::getEmpName, Employee::getSalary));
      System.out.println("resultRange3 "+resultRange3);
      
      Map<String, Integer> resultRange4 = List.of(
              new Employee(1001, "create", 101, 10000),
              new Employee(1002, "update", 101, 20000),
              new Employee(1003, "delete", 102, 40000),
              new Employee(1004, "select", 102, 50000),
              new Employee(1005, "insert", 103, 60000),
              new Employee(1006, "put", 102, 70000),
              new Employee(1007, "push", 101, 80000),
              new Employee(1008, "draft", 101, 90000)
          )
          .stream()
          .sorted(Comparator.comparing(Employee::getSalary).reversed())
          .limit(3)
          .collect(Collectors.toMap(
              Employee::getEmpName,
              Employee::getSalary,
              (e1, e2) -> e1,
              LinkedHashMap::new // ✅ Preserves insertion order
          ));
      System.out.println("resultRange3 "+resultRange4);
       //17. Check if All Match Condition
      
      boolean allHighEarners = List.of(
              new Employee(1001, "create", 101, 10000),
              new Employee(1002, "update", 101, 20000),
              new Employee(1003, "delete", 102, 40000),
              new Employee(1004, "select", 102, 50000),
              new Employee(1005, "insert", 103, 60000),
              new Employee(1006, "put", 102, 70000),
              new Employee(1007, "push", 101, 80000),
              new Employee(1008, "draft", 101, 90000)
          ).stream()
              .noneMatch(emp -> emp.getSalary() > 89000);
      
      System.out.println("Do all employees earn more than 30,000? " + allHighEarners);
      
       //18. Check if Any Name Starts with 'A'
      
     List<Employee> strartwith = List.of(
              new Employee(1001, "create", 101, 10000),
              new Employee(1002, "update", 101, 20000),
              new Employee(1003, "delete", 102, 40000),
              new Employee(1004, "select", 102, 50000),
              new Employee(1005, "insert", 103, 60000),
              new Employee(1009, "insert", 103, 50000),
              new Employee(1006, "put", 102, 70000),
              new Employee(1007, "push", 101, 80000),
              new Employee(1008, "draft", 101, 90000)
          ).stream().filter(x->x.getEmpName().startsWith("p")).collect(Collectors.toList());
     strartwith.forEach(x->System.out.println(x.getEmpid()));
     
//     System.out.println("STRARTWITH ::: "+strartwith.get(0).getEmpid());
     
       //19. Custom Collector: Joining Strings with Delimiter
     
     List<String> namesde = List.of("Alice", "Bob", "Charlie");

     String resultDelemeter = namesde.stream().collect(Collectors.joining(" | "));

     System.out.println("Joined: " + resultDelemeter);
     
       //20. Count Frequency of Words
     
     Map<String,Long> freqWords = List.of(
              "create","update","delete",
              "select","insert","put", "push","draft","draft"
         ).stream().collect(Collectors.groupingBy(String::toString,Collectors.counting()));
     
     System.out.println("FREQWORDS ::: "+freqWords);
       
       
	}

}

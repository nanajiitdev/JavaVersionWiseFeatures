package com.java.eight;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class java8Test {

	public static void main(String[] args) {
//		String  optstring="nanaji";
		String  optstring=null;
	  Optional<String> opt=Optional.ofNullable(optstring);
	  String optresult =opt.orElse("String has not data..."); 
	  System.out.println(">>>>>>>>>>>>>>>>>>>"+optresult);
	  
	  
	  String name = "Alice";
	  Optional<String> optionalName = Optional.ofNullable(name);
	  // Use isPresent() to check if a value exists
	  if (optionalName.isPresent()) {
	      System.out.println("Value is present: " + optionalName.get());
	  }

	  // Use orElse() to provide a default value if the optional is empty
	  String value = optionalName.orElse("Default Value"); // Value will be "Alice"
	  System.out.println("RESULT  >>> "+value);

	  String nullString = null;
	  Optional<String> emptyOptional = Optional.ofNullable(nullString);
	  String result = emptyOptional.orElse("Default Value"); // result will be "Default Value"
	  System.out.println("result  >>> "+result );
	  
	  String strcheck ="mugdha";
//	  String strcheck =null;
	  Optional<String> optStr = Optional.ofNullable(strcheck);
	   String resultval = optStr.orElse("no data may be null...");
	  System.out.println("resu >>> "+resultval);
	  
	  List<String> list = Arrays.asList("a", "b", "c");
	  list.forEach(x -> System.out.println(">>>>>"+x));
	  list.forEach(System.out::println);  // Instead of list.forEach(x -> System.out.println(x));

	  

	}

}

package com.Functional_Interfaces;

import java.util.Arrays; 
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class Predicate_Func_Interface {

	public static void main(String[] args) {
		//1.Predicate->used for conditional check,filtering and validation checks
		//- Accepts an argument of type T.
		//- Returns a boolean result.
  
		/* Default methods
		 * - and(Predicate other) → Combines two predicates with logical AND.
           - or(Predicate other) → Combines two predicates with logical OR.
           - negate() → Negates the predicate result.
         //Static methods
           - isEqual(Object targetRef) → Tests if two objects are equal.*/
		
		//Example basic predicate
		Predicate<Integer> isEven = num->num%2==0;
        System.out.println("Is 10 even? " + isEven.test(10)); // true
        System.out.println("Is 15 even? " + isEven.test(15)); // false
        
        //predicate with and or and negate
        Predicate<String> startsWithA = str -> str.startsWith("A");
        Predicate<String> lengthGreaterThan3 = str -> str.length() > 3;

        // AND condition
        System.out.println(startsWithA.and(lengthGreaterThan3).test("Apple")); // true

        // OR condition
        System.out.println(startsWithA.or(lengthGreaterThan3).test("Bat")); // true

        // Negate condition
        System.out.println(startsWithA.negate().test("Banana")); // true
        
        //predicate in filtering list
        
        List<String> names = Arrays.asList("Alice", "Bob", "Ankit", "John");

        Predicate<String> startsWithA1 = str -> str.startsWith("A");

        names.stream()
             .filter(startsWithA1)
             .forEach(System.out::println);
        
        //Bipredicate Functional Interface
        /*- Definition: Represents a boolean-valued function of two arguments
         * - Accepts two inputs (T and U).
           - Returns true or false based on the condition.
         * - Default Methods:
           - and(BiPredicate other) → Combines two conditions with logical AND.
           - or(BiPredicate other) → Combines two conditions with logical OR.
           - negate() → Negates the condition result.
 */       
        //Basic Bipredicate 
        BiPredicate<String, Integer> lengthMatches = (str, len) -> str.length() == len;

        System.out.println(lengthMatches.test("Hello", 5)); // true
        System.out.println(lengthMatches.test("Java", 10)); // false
        
        //Bipredicate with and , or and negate
        BiPredicate<Integer, Integer> isGreater = (x, y) -> x > y;
        BiPredicate<Integer, Integer> isEvenSum = (x, y) -> (x + y) % 2 == 0;

        // AND condition
        System.out.println(isGreater.and(isEvenSum).test(6, 4)); // true (6>4 and sum=10 is even)

        // OR condition
        System.out.println(isGreater.or(isEvenSum).test(3, 5)); // true (sum=8 is even)

        // Negate condition
        System.out.println(isGreater.negate().test(2, 5)); // true (2 is not greater than 5)
    
        //Bipredicate with filters
        List<String> names1 = Arrays.asList("Alice", "Bob", "Charlie", "David");

        BiPredicate<String, Integer> startsWithAndLength =
                (name, len) -> name.startsWith("A") && name.length() == len;

        names1.stream()
             .filter(name -> startsWithAndLength.test(name, 5))
             .forEach(System.out::println);


	}

}

package com.Functional_Interfaces;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Function_Func_interface {

	public static void main(String[] args) {
		// Function Functional Interface
		/*- Definition: Represents a function that accepts one argument of type T and produces a result of type R.
		 * - Purpose: Used for data transformation, mapping, and conversion logic.
		 * - Default Methods:
           - andThen(Function after) → Chains functions sequentially (first current, then after).
           - compose(Function before) → Chains functions in reverse order (first before, then current).
         *- Static Method:
          - identity() → Returns a function that always returns its input argument.
 */      
		//Basic function Example
		// Function to calculate square of a number
        Function<Integer, Integer> square = num -> num * num;

        System.out.println("Square of 5: " + square.apply(5));
        
        //Function Chaining with andThen()
        Function<Integer, Integer> square1 = num -> num * num;
        Function<Integer, Integer> doubleIt = num -> num * 2;

        // First square, then double
        Function<Integer, Integer> squareThenDouble = square1.andThen(doubleIt);

        System.out.println("Result: " + squareThenDouble.apply(3)); // (3*3) -> 9 -> (9*2) -> 18
        
        //Function with Compose
        Function<Integer, Integer> square11 = num -> num * num;
        Function<Integer, Integer> doubleIt1 = num -> num * 2;

        // First double, then square
        Function<Integer, Integer> doubleThenSquare = square11.compose(doubleIt1);

        System.out.println("Result: " + doubleThenSquare.apply(3)); // (3*2) -> 6 -> (6*6) -> 36
        
        //Function with Streams
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        Function<String, Integer> nameLength = str -> str.length();

        names.stream()
             .map(nameLength)
             .forEach(System.out::println);
        
        //BiFunction
        /*- Definition: Represents a function that takes two arguments (T and U) and produces a result (R).
         * - Purpose: Used for combining or transforming two values into one.
           - Default Method:
      - andThen(Function<? super R, ? extends V> after) → Chains another function to process the result.

         */
        //Basic BiFunction
     // BiFunction to add two integers
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;

        System.out.println("Sum: " + add.apply(10, 20));
        
        //BiFunction with andThen()
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        Function<Integer, String> toString = result -> "Result is: " + result;

        // First multiply, then convert to string
        String output = multiply.andThen(toString).apply(5, 4);

        System.out.println(output);
        
        //BiFunction in Collections
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 85);
        scores.put("Bob", 92);

        // Update score using BiFunction
        scores.replaceAll((name, score) -> score + 5);

        scores.forEach((name, score) -> System.out.println(name + " -> " + score));
   

   
    

	}

}

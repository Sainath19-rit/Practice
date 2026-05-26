package com.Functional_Interfaces;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Consumer_Func_Interface {

	public static void main(String[] args) {
		/*Consumer Functional Interface
		 *- Definition: Represents an operation that takes a single input argument and returns no result.
		 *- Purpose: Often used for operations like printing, logging, or modifying objects.
		 *- Default Methods:
          - andThen(Consumer<? super T> after) → Chains multiple consumers to run sequentially.
*/
		 //Basic Consumer
		// Consumer to print a string
        Consumer<String> printMessage = msg -> System.out.println("Message: " + msg);

        printMessage.accept("Hello, Consumer Interface!");
        
        //Consumer with andThen()
        Consumer<String> toUpperCase = str -> System.out.println(str.toUpperCase());
        Consumer<String> printLength = str -> System.out.println("Length: " + str.length());

        // Chain Consumers
        Consumer<String> combined = toUpperCase.andThen(printLength);

        combined.accept("Java Consumer");
        
        //Consumer in Collection
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Consumer to print each number
        Consumer<Integer> printNumber = num -> System.out.println("Number: " + num);

        numbers.forEach(printNumber);
        
        //BiConsumer 
        /*- Definition: Represents an operation that takes two arguments and returns no result.
         * - Purpose: Useful for operations like logging, printing, updating state, or combining two values.
         * - Default Method:
           - andThen(BiConsumer<? super T, ? super U> after) → Chains two BiConsumers to run sequentially.
*/       
        //Basic BiConsumer
     // BiConsumer to print two values
        BiConsumer<String, Integer> printDetails = (name, age) ->
                System.out.println(name + " is " + age + " years old");

        printDetails.accept("Alice", 25);
        printDetails.accept("Bob", 30);
        
        //BiConsumer with andthen()
        BiConsumer<String, String> greet = (first, last) ->
        System.out.println("Hello " + first + " " + last);

        BiConsumer<String, String> printLength1 = (first, last) ->
        System.out.println("Length: " + (first.length() + last.length()));

// Chain BiConsumers
        BiConsumer<String, String> combined1 = greet.andThen(printLength1);

        combined1.accept("John", "Doe");
        
        //BiConsumer in Collections
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 85);
        scores.put("Bob", 92);
        scores.put("Charlie", 78);

        // BiConsumer to print key-value pairs
        BiConsumer<String, Integer> printEntry = (name, score) ->
                System.out.println(name + " scored " + score);

        scores.forEach(printEntry);

        




	}

}

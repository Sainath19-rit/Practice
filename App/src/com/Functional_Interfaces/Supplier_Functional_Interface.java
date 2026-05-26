package com.Functional_Interfaces;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Supplier_Functional_Interface {

	public static void main(String[] args) {
		/*Supplier Functional Interface
		 * - Definition: Represents a supplier of results. It does not take any input but returns a value.
		 * - Purpose: Used when you need to defer value creation, generate values on demand,
		   or provide objects repeatedly.
*/       
		//Example for basic Supplier
		// Supplier that returns a fixed string
        Supplier<String> messageSupplier = () -> "Hello from Supplier!";

        System.out.println(messageSupplier.get());
        
        //Supplier for Random Numbers
        Supplier<Integer> randomNumberSupplier = () -> new Random().nextInt(100);

        System.out.println("Random Number: " + randomNumberSupplier.get());
        System.out.println("Another Random Number: " + randomNumberSupplier.get());
        
        //Supplier with Streams
        Supplier<String> supplier = () -> "Supplied Value";

        // Generate 5 values using Supplier
        Stream.generate(supplier)
              .limit(5)
              .forEach(System.out::println);

   


	}

}

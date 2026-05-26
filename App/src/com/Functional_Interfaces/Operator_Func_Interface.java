package com.Functional_Interfaces;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class Operator_Func_Interface {

	public static void main(String[] args) {
		//UnaryOperator Functional Interface 
		/*- Definition: A functional interface that takes a single argument of type T and returns a result of the same type T.
		 * - Purpose: Used for operations like transformations, updates, or modifications where input and output are of the same type.
		 */
		//Basic UnaryOperator
		 // UnaryOperator to square a number
        UnaryOperator<Integer> square = num -> num * num;

        System.out.println("Square of 5: " + square.apply(5));
        
        //UnaryOperator with Strings
        // UnaryOperator to convert string to uppercase
        UnaryOperator<String> toUpperCase = str -> str.toUpperCase();

        System.out.println(toUpperCase.apply("java unaryoperator"));
        
        //UnaryOperator in Collections
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // UnaryOperator to add a suffix
        UnaryOperator<String> addSuffix = name -> name + " (User)";

        names.replaceAll(addSuffix);

        names.forEach(System.out::println);
        
        //BinaryOperator Functional Interface
        /*- Definition: Represents an operation upon two operands of the same type, producing a result of the same type.
         * - Purpose: Used for mathematical operations, string concatenations, or combining objects of the same type.
           - Static Utility Methods:
           - minBy(Comparator<? super T> comparator) → Returns the smaller of two elements.
           - maxBy(Comparator<? super T> comparator) → Returns the larger of two elements.
 */        
        //Basic Binary Operator
        // BinaryOperator to add two integers
        BinaryOperator<Integer> add = (a, b) -> a + b;

        System.out.println("Sum: " + add.apply(10, 20));
        
        //Binary Operator with Strings
     // Concatenate two strings
        BinaryOperator<String> concat = (s1, s2) -> s1 + " " + s2;

        System.out.println(concat.apply("Hello", "World"));
        
        //using minBy and maxBy
        BinaryOperator<Integer> minBy = BinaryOperator.minBy(Comparator.naturalOrder());
        BinaryOperator<Integer> maxBy = BinaryOperator.maxBy(Comparator.naturalOrder());

        System.out.println("Min: " + minBy.apply(10, 20));
        System.out.println("Max: " + maxBy.apply(10, 20));
        
        //BinaryOperator in Streams
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        BinaryOperator<Integer> sum = (a, b) -> a + b;

        int result = numbers.stream().reduce(0, sum);

        System.out.println("Sum of list: " + result);





	}

}

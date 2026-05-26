package com.Java;

import java.util.Arrays; 
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Strings_streams {

	public static void main(String[] args) {
		//given sentence ,find the word that has highest length
		String sen="I am learning Java STreams";
		String res=Arrays.stream(sen.split(" ")).max(Comparator.comparing(String::length)).get();
		System.out.println(res);
		
		//remove duplicates from the string and return in same order
		
		//ip="dabcadefg"...op=dabcefg
		
		String s="dabcadefg";
		s.chars().distinct().mapToObj(x->(char) x).forEach(System.out::print);
		//way2
		
		Arrays.stream(s.split("")).distinct().forEach(System.out::print);
		//given sentence find the word that has the 2nd highest length
		
		String a="I am learningsss Streamssssssssss api in java";
		String o=Arrays.stream(a.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
	    System.out.println(o);
	    
	    //given sentence find the 2nd highest length word in a sentence
	    //ip="I am learning java streams" ,op=7
	  Integer n= Arrays.stream(a.split(" ")).map(x->x.length()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	   System.out.println(n);
	   
	   List<String> words= Arrays.asList("java", "spring", "java", "docker",
               "spring", "java", "kafka");
	   Map<String, Long>map=words.stream()
			   .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	   System.out.println(map);
	   
	   map.entrySet().stream().filter(e->e.getValue()==1)
	   .forEach(e->System.out.println(e.getKey()+"->"+e.getValue()));
	   
	    
	}

}

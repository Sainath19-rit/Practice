package com.Java;

import java.util.Arrays;import java.util.Comparator;    
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class streams {

	public static void main(String[] args) {
		//find a list of integers to find all even numbers
		List<Integer> list = Arrays.asList(10,15,8,49,25,98,98,32,15);
		List<Integer> even = list.stream().filter(e->e%2==0).collect(Collectors.toList());
		System.out.println(even);
		
		//find list of integers starting with 1
		List<String> stw = list.stream().map(n->n.toString()).filter(n->n.startsWith("1")).collect(Collectors.toList());
        System.out.println(stw);
        
        // find eliminate the duplicate elements
        List<Integer> dl = list.stream().distinct().collect(Collectors.toList());
        System.out.println(dl);
        //find duplicate elements
        Set<Integer> set = new HashSet<>();
        List<Integer> rd = list.stream().filter(n->!set.add(n)).collect(Collectors.toList());
        System.out.println(rd);
        
        //find the first element in th list
        
         Integer fe = list.stream().findFirst().get();
         System.out.println(fe);
         
         //find the max number in given list
         
       Integer max = list.stream().max((a,b)->a.compareTo(b)).get();
       System.out.println(max);
       Integer min = list.stream().min((a,b)->a.compareTo(b)).get();
       System.out.println(min);
       
       //sorting
       List<Integer> sl = list.stream().sorted().collect(Collectors.toList());
       System.out.println(sl);
       //sorting descending
       List<String> charlist = Arrays.asList("AA","BB","AA","CC");
       List<String> sortedDesc = charlist.stream()
    	        .sorted(Comparator.reverseOrder())
    	        .collect(Collectors.toList());

    	System.out.println(sortedDesc);
    	
       List<String> Strlist = List.of("apple","banana","cat","date");
       
       List<String> sortedDesc1 = Strlist.stream()
    	        .sorted(Comparator.reverseOrder())
    	        .collect(Collectors.toList());

    	System.out.println(sortedDesc1);
       String input="java program is awesome";
       
       String str = "programming";
       Map<Character, Long> map= str.chars().mapToObj(n->(char)n)
    		   .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
       System.out.println(map);
       //printting repeated characters
       Map<Character, Long> repc = map.entrySet().stream().filter(entry->entry.getValue()==1)
                                   .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
       System.out.println(repc);
       
       //first non repeated character
       Optional<Character> fnr = map.entrySet().stream().filter(entry->entry.getValue()==1)
                                  .map(Map.Entry::getKey).skip(1).findFirst();
       System.out.println(fnr);
       
       List<List<String>> nestedlist=Arrays.asList(Arrays.asList("A","B"),Arrays.asList("C","D"),
    		                                 Arrays.asList("E","F"),Arrays.asList("G","H"));
       List<String> fl=nestedlist.stream().flatMap(List::stream).collect(Collectors.toList());
       System.out.println(fl);
       
       List<String> sen=Arrays.asList("Java is powerful","Streams are useful");
       List<String> words = sen.stream().flatMap(sens->Arrays.stream(sens.split(" ")))
    		   .collect(Collectors.toList());
       System.out.println(words);
       
       Optional<String> opt =Optional.of("");
       System.out.println(opt);
       Optional<String>opt1 = Optional.ofNullable("uygayugs");
       System.out.println(opt1);
       
       }

}

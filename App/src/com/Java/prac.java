package com.Java;

import java.security.KeyStore.Entry;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class prac {

	public static void main(String[] args) {
		//10,15,8,49,25,98,98,32,15
		//find a list of integers to find all even numbers
		List<Integer> list = Arrays.asList(10,15,8,49,25,98,98,32,15);
		List<Integer> even = list.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(even);
		
		//find list of integers starting with 1
		List<String> sw = list.stream().map(n->n.toString(n)).filter(e->e.startsWith("1")).collect(Collectors.toList());
		System.out.println(sw);
		
		 // find eliminate the duplicate elements
		List<Integer> dp = list.stream().distinct().collect(Collectors.toList());
		System.out.println(dp);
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
        List<Integer> sort = list.stream().sorted().collect(Collectors.toList());
        System.out.println(sort);
        
      //Reverse String input = Sainath,,,,,,op=htanias
        
        String st = "Sainath";
        StringBuilder sb= new StringBuilder();
        sb.append(st);
        System.out.println(sb.reverse());
        
       String  rev="";
       for(int i =st.length()-1; i>=0;i--) {
    	   rev = rev+st.charAt(i);
       }System.out.println(rev);
       
     //Remove duplicate characters in string,,,  ip="programming".....op="poraming"
       StringBuilder sb1 = new StringBuilder();
       st.chars().distinct().forEach(c->sb1.append((char)c));
       System.out.println(sb1);
       
       //using set 
       StringBuilder sb2 = new StringBuilder();
       Set<Character> swe =new LinkedHashSet<Character>();
       for(int i=0;i<st.length();i++) {
    	   swe.add(st.charAt(i));
       }
       for(Character c: swe) {
    	   sb2.append(c);
       }
       System.out.println(sb2);
       
    // program to reverse each word of string  ip = "java code",,,,op="avaj edoc"
       
       String st1 = "java code";
       String words [] = st1.split(" ");
       String rew = "";
       for (String word : words) {
    	  String  re = "";
    	  for(int i=word.length()-1;i>=0;i--) {
    		  re = re+word.charAt(i);
    	  }
    	  rew = rew+re+" ";
       }System.out.println(rew);
       
     //program to find occurrence of each character in a string ip="hello"...op= h-1 e-1 l-2 0-1
       
       String st2 = "hheeeeetello";
       Map<Character,Integer> mp = new LinkedHashMap<Character,Integer>();
      char [] cd= st2.toCharArray();
      for(char c : cd) {
    	  if(!mp.containsKey(c)) {
    		  mp.put(c, 1);
    	  }
    	  else {
    		  int val = mp.get(c);
    		  mp.put(c, val+1);
    	  }
      }System.out.println(mp);
           for(java.util.Map.Entry<Character, Integer> entry :  mp.entrySet()) {
        	   if(entry.getValue()==1) {
        		   System.out.println(entry.getKey());
        		   break;
        	   }
           }
         //given sentence ,find the word that has highest length
   		String sen="I am learning Java STreams";
   		String wr =Arrays.stream(sen.split(" ")).max(Comparator.comparing(String::length)).get();
   		System.out.println(wr);
   		
   	//remove duplicates from the string and return in same order
		
   			//ip="dabcadefg"...op=dabcefg
   			
   			String s="dabcadefg";
   			Arrays.stream(s.split("")).distinct().forEach(System.out::print);
   			
   		//given sentence find the word that has the 2nd highest length
   			String a="I am learningsss Streamssssssssss api in java";
   			String n =Arrays.stream(a.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
   			System.out.println("\n"+n);
   			
   		//given sentence find the 2nd highest length word in a sentence
   		    //ip="I am learning java streams" ,op=7
   			
   			String ip = "I am learning java streams";
   			Integer w =Arrays.stream(ip.split(" ")).map(x -> x.length()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		    System.out.println(w);
		
	    	
	    
		
		
	    
		
		
		
		
		// TODO Auto-generated method stub

	}

}

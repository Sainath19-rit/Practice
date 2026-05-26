package com.Java;

import java.util.Arrays;   
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class test {

	

	public static void main(String[] args) {
		
		
		//Strings
		//Reverse String input = Sainath,,,,,,op=htanias
		
		
		//1st way
		
		 String str="Sainath";
		 StringBuilder sb = new StringBuilder();
		 sb.append(str);
		 System.out.println(sb.reverse());
		 
		 // way 2
		 String rev ="";
		 for(int i=str.length()-1;i>=0;i--) {
			 char ch=str.charAt(i);
			   rev=rev+ch;
		
		 }System.out.println(rev);
		 
		 //Remove duplicate characters in string,,,  ip="programming".....op="poraming"
		 
		 //using java 8
		 
		 String str1="programming";
		 StringBuilder sb1 = new StringBuilder();
		  str1.chars().distinct().forEach(c->sb1.append((char)c));
		  System.out.println(sb1);
		  
		  //2 using char array
		  StringBuilder sb2 = new StringBuilder();
		  
		  char[] arr=str1.toCharArray();
		  for(int i=0;i<arr.length;i++) {
			  boolean rep=false;
			  for(int j=i+1;j<arr.length;j++) {
				  if (arr[i]==arr[j]) {
					 rep = true;
					 break;
				  }
			  }
			  if(!rep) {
				  sb2.append(arr[i]);
			  }
		  }System.out.println(sb2);
		  
		 //using set 
		  StringBuilder sb3=new StringBuilder();
		  Set<Character> ch1=new LinkedHashSet();
		  for(int i=0;i<str1.length();i++) {
			  ch1.add(str1.charAt(i));
		  }
		  for(Character c : ch1) {
			  sb3.append(c);
		  }
		 System.out.println(sb3);
		 
		 // program to reverse each word of string  ip = "java code",,,,op="avaj edoc"
		 
		 String str2="java code";
		 String words[] =str2.split(" ");
		 String reverse="";
		for (String word : words) {
			 String revw="";
			 for(int i=word.length()-1;i>=0;i--) {
				revw=revw+word.charAt(i) ;
			 }reverse = reverse+revw+" ";
		 }
		 
		 System.out.println(reverse);
		 
		 //program to find occurrence of each character in a string ip="hello"...op= h-1 e-1 l-2 0-1
		 String str3="hello";
		 Map<Character,Integer> map = new HashMap();
		char [] ch=str3.toCharArray();
		for (char c: ch) {
			if(!map.containsKey(c)) {
				map.put(c, 1);
			}else {
				int val=map.get(c);
				map.put(c, val+1);
			}
			
		}System.out.println(map);
		
		//finding first non repeated char in given string  ip="AABCDE"...OP=B
		
		String str4="AABCDEBCDDDDDAAABBB";
		for(int i=0;i<str4.length();i++) {
			boolean b=true;
			for (int j=0;j<str4.length();j++) {
				if( i!=j && str4.charAt(i)==str4.charAt(j)) {
					b=false;
					break;
				}
			}
			if(b) {
				System.out.println(str4.charAt(i));
				break;
			}
		}
		//using collection
		Map<Character, Integer> map1=new HashMap();
		for(int i=0;i<str4.length();i++) {
			 char h =str4.charAt(i);
			 if(!map1.containsKey(h)) {
				 map1.put(h, 1);
			 }else {
				int val1= map1.get(h);
				map1.put(h, val1+1);
			 }
			 
		}System.out.println(map1);
		for(Entry<Character, Integer> entryset :map1.entrySet()) {
			if(entryset.getValue()==1) {
				System.out.println(entryset.getKey());
			}
		}
		
		//java program to replace a character with its occurance in  given string
		//ip="opentext.......op="open1ex2
		 String ip="opentext";
		 char cha='t';
		 if(ip.indexOf(cha)==-1) {
			System.out.println("given character is not present in string"); 
			System.exit(0);
		 }
		 int ct=1;
		 char []arr1 =ip.toCharArray();// o p e n t e x t
		 for(int i=0;i<arr1.length;i++) {
			 if(arr1[i]==cha) {
				 arr1[i]=String.valueOf(ct).charAt(0);
				 ct++;
			 }
		 }System.out.println(Arrays.toString(arr1));
		 
		 //interview coding questions
		 String sen = "MY NAME IS KUMAR";
		 String words1 []= sen.split(" ");
		 String revsen = "";
		 StringBuilder sb4 = new StringBuilder();
		 
		 for(int i=words1.length-1;i>=0;i--) {
			 
			//sb4.append(words1[i]+" ");
			 revsen=revsen+words1[i]+" ";
			 
		 }System.out.println(revsen);
		 
		 String news=sen.replaceAll(" ", "").toLowerCase();
		 System.out.println(news);
		 char [] sc = news.toCharArray();
		 Map<Character,Integer> nap = new HashMap<>();
		 for(char v: sc) {
			 if(!nap.containsKey(v)) {
				nap.put(v, 1); 
			 }else {
				 int val = nap.get(v);
				 nap.put(v, val+1);
			 }
		 }System.out.println(nap);
		
		
		
		
		
		
	}
	
	

}

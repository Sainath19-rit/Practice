package Practice;

import java.security.KeyStore.Entry;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Practice {

	public static void main(String[] args) {
		//find a list of integers to find all even numbers
		List<Integer> list = Arrays.asList(1,44,12,3,4,15,67,8,199,4,15,67,12);
		List<Integer> even = list.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(even);
		
		//find list of integers starting with 1
		List<String> one = list.stream().map(n-> n.toString()).filter(m->m.startsWith("1")).collect(Collectors.toList());
		System.out.println(one);
		
		// find eliminate the duplicate elements
		List<Integer>  dup = list.stream().distinct().collect(Collectors.toList());
		System.out.println(dup);
		//using set
		HashSet<Integer> set = new HashSet<>();
		List<Integer> dup1 = list.stream().filter(n->set.add(n)).collect(Collectors.toList());
		System.out.println(set);
		
		//find the max number in given list
		Integer max = list.stream().max((a,b)->a.compareTo(b)).get();
		System.out.println(max);
		
		//find min numner in given list
		Integer min = list.stream().min((a,b)-> a.compareTo(b)).get();
		System.out.println(min);
		
		String str="Sainath";
		//reverse a string
		String rev = "";
		for (int i=str.length()-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}
		System.out.println(rev);
		//using StringBuilder
		StringBuilder sb = new StringBuilder();
		sb.append(str);
		System.out.println(sb.reverse());
		
		//Remove duplicate characters in string,,,  ip="programming".....op="poraming"
		String str1 = "programming";
		StringBuilder sb2 = new StringBuilder();
		Set<Character> set1 = new LinkedHashSet<>();
		for(int i=0; i<str1.length();i++) {
			set1.add(str1.charAt(i));
		}System.out.println(set1);
		
		for(char c : set1) {
			sb2.append(c);
		}System.out.println(sb2);
		
		// program to reverse each word of string  ip = "java code",,,,op="avaj edoc"
		String str3 = "java code";
		String[] words = str3.split(" ");
		String revstr = "";
		System.out.println(Arrays.toString(words));
		for (String word : words) {
			String revw = "";
			for (int i =word.length()-1;i>=0;i--) {
				revw = revw+word.charAt(i);
			}
			revstr = revstr+revw+ " ";
		}System.out.println(revstr);
		
		//program to find occurrence of each character in a string ip="hello"...op= h-1 e-1 l-2 0-1
		 
		String str4 = "hheellooddeefyyg";
		char[] ca =str4.toCharArray();
		Map<Character, Integer> map = new LinkedHashMap<>();
		for ( char r : ca) {
			if(!map.containsKey(r)) {
				map.put(r,1);
			}
			else {
				int val = map.get(r);
				map.put(r, val+1);
			}
		}System.out.println(map);
		
		for(java.util.Map.Entry<Character, Integer> entryset:map.entrySet()) {
			if (entryset.getValue()==1) {
				System.out.println(entryset.getKey());
				break;
			}
			
		}
		//java program to replace a character with its occurance in  given string
				//ip="opentext.......op="open1ex2
		
		String str5 = "opentext";
		char ch = 't';
		if (str5.indexOf(ch)==-1) {
			System.out.println("given charcrer doesnt exist");
			System.exit(0);
		}
		int ct =1;
		char cd []=str5.toCharArray();
		for(int i =0; i<cd.length;i++) {
			if (cd[i]==ch) {
				cd[i] = String.valueOf(ct).charAt(0) ;
				ct++;
			}
		}System.out.println(Arrays.toString(cd));
		
		
				
		
		

	}

}

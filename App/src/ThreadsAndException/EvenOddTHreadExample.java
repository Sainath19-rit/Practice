package ThreadsAndException;

import java.util.Arrays;
import java.util.List;

public class EvenOddTHreadExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        
        for(int num : numbers) {
        	Thread t = new Thread(()->{
        		if(num%2==0) {
        			System.out.println(num+"is Even | thread :"+Thread.currentThread().getName());
        		}else {
        			System.out.println(num+"is Odd | thread :"+Thread.currentThread().getName());
        		}
        	});
        	t.start();
        }
        
        //using streams
        numbers.stream().forEach(num->{
        	if(num%2==0) {
        		System.out.println(num+"   is Even");
        	}else {
        		System.out.println(num+"    is ODD");
        	}
        });
        
        //way 2
        numbers.stream().map(num->num+"is"+(num%2==0?" =Even":" =Odd"))
        		.forEach(System.out::println);

       
    }
}


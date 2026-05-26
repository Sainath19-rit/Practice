package Recursions;

public class Recursions {

	public static void main(String[] args) {
		int n=5;
		System.out.println(fact(n));
		
		
		

	}
	
	//factorial 
	public static int factorial(int n) {
		if(n==0) {
		return 1;
		}
		else {
			return n*factorial(n-1);
		}
		
	}
	
	//fact
	public static int fact(int n) {
		if(n==0) {
			return 1;
		}
		else {
			return n*fact(n-1);
		}
	}
	
	
	


}

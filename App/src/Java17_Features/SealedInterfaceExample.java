package Java17_Features;

public class SealedInterfaceExample {

	public sealed interface Payment
	permits CreditCardPayment, UpiPayment {
		void pay();
	}

	public final class CreditCardPayment implements Payment {
	    public void pay() {
	        System.out.println("Paid using Credit Card");
	    }
	}
 
	public non-sealed class UpiPayment implements Payment {
	    public void pay() {
	        System.out.println("Paid using UPI");
	    }
	}


}

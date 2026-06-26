package StrategyDesignPattern;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		PaymentContext p=new PaymentContext(new CreditCardPayment());
//		p.makePayment(1000);
//		
//		PaymentContext p1=new PaymentContext(new PayPalPayment());
//		p1.makePayment(10000);
		//use one context for better version
		 PaymentStrategy creditCard =
	                new CreditCardPayment();

	        PaymentContext context =
	                new PaymentContext(
	                        creditCard);

	        context.makePayment(5000);

	        System.out.println();

	        PaymentStrategy paypal =
	                new PayPalPayment();

	        context =
	                new PaymentContext(
	                        paypal);

	        context.makePayment(3000);

	}

}

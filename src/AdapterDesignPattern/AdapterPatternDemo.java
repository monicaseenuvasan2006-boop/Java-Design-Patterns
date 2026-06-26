package AdapterDesignPattern;

public  class AdapterPatternDemo {

    public static void main(String[] args) {

    	PaymentProcessor paypal =
                new PayPalAdapter();

    	PaymentProcessor stripe =
                new StripeAdapter();
    	
    	PaymentProcessor razor =
                new RazorpayAdapter();

        paypal.processPayment(1000);

        stripe.processPayment(2500);
        
        razor.processPayment(3000);
    }
}
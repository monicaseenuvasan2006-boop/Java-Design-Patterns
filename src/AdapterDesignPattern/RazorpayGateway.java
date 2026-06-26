package AdapterDesignPattern;

public class RazorpayGateway {

    public void payNow(double amount) {
        System.out.println("Payment of Rs." + amount +
                           " processed through Razorpay");
    }
}
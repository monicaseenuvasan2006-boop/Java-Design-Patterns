package StrategyDesignPattern;

public class PayPalPayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
        System.out.println(
                "Paid Rs." + amount +
                " using PayPal");

	}

}

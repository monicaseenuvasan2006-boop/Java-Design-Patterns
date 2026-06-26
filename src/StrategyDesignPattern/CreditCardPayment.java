package StrategyDesignPattern;

public class CreditCardPayment implements PaymentStrategy
{

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println(
                "Paid Rs." + amount +
                " using Credit Card");
		
	}

}

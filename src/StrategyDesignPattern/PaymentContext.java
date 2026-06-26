package StrategyDesignPattern;

public class PaymentContext {
	PaymentStrategy p;

	public PaymentContext(PaymentStrategy p) {
		super();
		this.p = p;
	}
	public void makePayment(
            double amount) {

        p.pay(amount);
    }
	

}

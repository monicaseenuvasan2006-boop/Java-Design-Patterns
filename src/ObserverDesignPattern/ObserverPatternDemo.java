package ObserverDesignPattern;

public class ObserverPatternDemo {

    public static void main(String[] args) {

        StockMarket stockMarket =
                new StockMarket();

        Observer mobileUser =
                new MobileApp("Monii");

        Observer webUser =
                new WebApp("Kaviya");

        stockMarket.registerObserver(
                mobileUser);

        stockMarket.registerObserver(
                webUser);

        stockMarket.setStockPrice(
                "TCS",
                4200.50);

        System.out.println();

        stockMarket.setStockPrice(
                "Infosys",
                1750.25);
        stockMarket.notifyObservers();
        stockMarket.deregisterObserver(webUser);
        stockMarket.notifyObservers();
        
       
    }
}

package ProxyDesignPattern;

public  class ProxyPatternDemo {

    public static void main(String[] args) {

        Image image =
                new ProxyImage("nature.jpg");

        System.out.println(
                "Proxy object created");

        System.out.println();

        image.display();

        System.out.println();

        image.display();
    }
}
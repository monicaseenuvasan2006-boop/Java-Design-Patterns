package BuilderDesignPattern;

public class TestBuilder {

    public static void main(String[] args) {

        Computer gamingPC =
                new Computer.Builder()
                        .cpu("Intel i9")
                        .ram("32GB")
                        .storage("2TB SSD")
                        .graphicsCard("RTX 4090")
                        .build();

        Computer officePC =
                new Computer.Builder()
                .cpu("Intel i5")
                .ram("8GB")
                        .build();
        //if u want to use for compulsory attributes
        /*Computer gamingPC =
        	    new Computer.Builder(
        	            "Intel i9",
        	            "32GB"
        	    )
        	    .storage("2TB SSD")
        	    .graphicsCard("RTX 4090")
        	    .build();*/

        System.out.println(gamingPC);
        System.out.println(officePC);
    }
}
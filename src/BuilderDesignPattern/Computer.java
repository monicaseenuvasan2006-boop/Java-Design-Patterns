package BuilderDesignPattern;

public class Computer {
	private final String cpu;
    private final String ram;
    private final String storage;
    private final String graphicsCard;
    //moni here the constructor is private because to restrict obj creation 
    private Computer(Builder builder) {

        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }
    @Override
	public String toString() {
		return "Computer [cpu=" + cpu + ", ram=" + ram + ", storage=" + storage + ", graphicsCard=" + graphicsCard
				+ "]";
	}
	public static class Builder {
    	private  String cpu;
    	private   String ram;
    	private String storage;
    	private String graphicsCard;
    	/* public Builder(String cpu, String ram) {
    	        this.cpu = cpu;
    	        this.ram = ram;
    	    }*///for manditory attributes if u want then decalre attributes as final keyword okay
    	public Builder cpu(String cpu) {
    	    this.cpu = cpu;
    	    return this;
    	}
    	public Builder ram(String ram) {
    	    this.ram = ram;
    	    return this;
    	}
    	public Builder storage(String storage) {
    	    this.storage = storage;
    	    return this;
    	}
    	public Builder graphicsCard(String graphicsCard) {
    	    this.graphicsCard = graphicsCard;
    	    return this;
    	}
    	public Computer build() {
    	    return new Computer(this);
    	}
    }

}

package SingleTonDesignPattern;

public class Logger {
	private static Logger obj;

    private Logger() {
        System.out.println("Logger Object Created");
    }
  
    public static Logger getInstance() {

    	 synchronized(Logger.class) {//synchronized y becoz to avoid multithreading

             if(obj == null) {
                 obj = new Logger();
             }
         }

        return obj;
    }


}

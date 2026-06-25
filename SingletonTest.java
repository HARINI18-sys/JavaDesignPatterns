class Logger{
private static Logger instance;
private Logger(){
System.out.println("Logger instance created.");
}
public static synchronized Logger getInstance(){
if(instance==null){
instance=new Logger();
}
return instance;
}
public void log(String message){
System.out.println("[LOG] "+message);
}
}
public class SingletonTest{
public static void main(String[] args){
Logger logger1=Logger.getInstance();
Logger logger2=Logger.getInstance();
logger1.log("First log message");
logger2.log("Second log message");
if(logger1==logger2){
System.out.println("Same instance confirmed. Singleton works!");
}
}
}
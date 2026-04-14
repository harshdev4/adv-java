abstract class Vehicle{
    abstract public void start();
    abstract public void stop();
    public void horn(){
        System.out.println("Bike horn");
    }
}
class Bike extends Vehicle{
    public void start(){
        System.out.println("start bike");
    }
    public void stop(){
        System.out.println("Stop bike");
    }
}
public class Abstarction {
    public static void main(String[] args) {
        Vehicle v=new Bike();
        v.start();
        v.stop();
        v.horn();
    }
}

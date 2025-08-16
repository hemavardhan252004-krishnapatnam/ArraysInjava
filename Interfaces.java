/* Write a Java program to implement an interface Vehicle with methods like start() and stop() and implement in Car, Bike. */

interface Vehicle{
    void start();
    void stop();
}
class car implements Vehicle{
    public void start(){
        System.out.println("the car has started");
    }
    public void stop(){
        System.out.println("the car has stopped");
    }
}
class bike implements Vehicle{
    public void start(){
        System.out.println("the bike had started");
    }public void stop(){
        System.out.println("the bike has stopped");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Vehicle mycar=new car();
        Vehicle mybike=new bike();
        mycar.start();
        mycar.stop();
        mybike.start();
        mybike.stop();
    }
    
}

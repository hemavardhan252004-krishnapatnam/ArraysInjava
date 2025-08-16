/*Create a class Shape with subclasses Circle and Rectangle and demonstrate polymorphism. */
class shape{
    void draw(){
        System.out.println("drawing shapes");
    }
}
class rectangle extends shape{
    @Override
    void draw(){
        System.out.println("drawing rectangle");
    }
}
class circle extends shape{
    @Override
    void draw(){
        System.out.println("drawing circle");
    }
}
public class Polymorphizm {
    public static void main(String[] args) {
        shape s;
        s=new circle();
        s.draw();
        s=new rectangle();
        s.draw();
    }
    
}

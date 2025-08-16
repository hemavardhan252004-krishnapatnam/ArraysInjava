/*Create a base class Shape and derive classes Circle, Rectangle, and Triangle. Use method overriding to calculate area. */
import java.util.*;
class Shape{
    double area;
    void calculateArea(){
        area=0;
    }
    void display(){
        System.out.println("Area is: "+area);
    }

}
class Circle extends Shape{
    int radius;
    Circle(int radius){
        this.radius=radius;
    }
    @Override
    void calculateArea(){
        area=((3.14)*(radius*radius));
    }
    @Override
    void display(){
        System.out.println("area of the circle is: "+area);
    }

}
class Rectangle extends Shape{
    int length;
    int bredth;
    Rectangle(int length,int bredth){
        this.length=length;
        this.bredth=bredth;
    }
    @Override
    void calculateArea(){
        area=((length*bredth));
    }
    @Override
    void display(){
        System.out.println("area of the Rectangle is: "+area);
    }


}
class Triangle extends Shape{
    int base;
    int height;
    Triangle(int base,int height){
        this.base=base;
        this.height=height;
    }
    @Override
    void calculateArea(){
        area=((0.5)*(base*height));
    }
    @Override
    void display(){
        System.out.println("area of the Triangle is: "+area);
    }

} 

public class AreaCalcuation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // Circle
        System.out.print("Enter radius of circle: ");
        int r = sc.nextInt();
        Circle c = new Circle(r);
        c.calculateArea();
        c.display();

        // Rectangle
        System.out.print("Enter length and breadth of rectangle: ");
        int l = sc.nextInt();
        int b = sc.nextInt();
        Rectangle rec = new Rectangle(l, b);
        rec.calculateArea();
        rec.display();

        // Triangle
        System.out.print("Enter base and height of triangle: ");
        int bt = sc.nextInt();
        int h = sc.nextInt();
        Triangle t = new Triangle(bt, h);
        t.calculateArea();
        t.display();


        sc.close();
    }
    
}

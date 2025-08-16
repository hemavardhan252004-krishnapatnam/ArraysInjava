class Overload{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(double a,double b,double c){
        return a+b+c;
    }
}
public class MethodOverload {
    public static void main(String[] args) {
        Overload obj=new Overload();
        System.out.println(obj.add(2,3));
        System.out.println(obj.add(2.5, 3.45));
        System.out.println(obj.add(23, 44, 76));
        System.out.println(obj.add(7.85, 93.87, 0.05));
    }
}

/* Write a class hierarchy for Animal → Dog, Cat and demonstrate method overriding. */
class Animal{
    void AnimalSound(){
        System.out.println("the given Animal sounds as: ");
    }
}
class Dog extends Animal{
    @Override
    void AnimalSound(){
        System.out.println("the dog barks As bow bow");
    }

}
class Cat extends Animal{
    @Override
    void AnimalSound(){
        System.out.println("the cat Sounds as meow meow");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        Animal obj=new Animal();
        obj.AnimalSound();
        Cat obj1=new Cat();
        obj1.AnimalSound();
        Dog obj2=new Dog();
        obj2.AnimalSound();
    }
}

interface Animal {
    void eat();
}
class Dog implements Animal {
    void bark() {
        System.out.println("The dog barks.");
    }

    @Override
    public void eat() {
        System.out.println("eat method from do class");
    }
}
public class InheritEx {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}
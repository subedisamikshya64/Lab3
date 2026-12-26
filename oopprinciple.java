package lab3;

abstract class Animal {
    private String name;
    // Encapsulation
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    // Abstraction
    abstract void sound();
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println(getName() + " barks");
    }
}
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println(getName() + " meows");
    }
}
public class oopprinciple {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.setName("Dog");
        Cat c = new Cat();
        c.setName("Cat");
        Animal a1 = d;
        Animal a2 = c;
        a1.sound();
        a2.sound();
    }
}


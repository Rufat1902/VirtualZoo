package entities;

public abstract class Animal {

//    Attribute

    private String name;
    private int age;

//    Construct

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

//    Method

    public void makeSound() {

    }

//    Getter

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}

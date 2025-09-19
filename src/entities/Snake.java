package entities;

public class Snake extends Animal {

//    Construct

    public Snake(String name, int age) {
        super(name, age);
    }

//    Method

    @Override
    public void makeSound() {
        System.out.println("Hissss");
    }
}

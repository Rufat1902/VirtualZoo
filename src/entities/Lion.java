package entities;

import interfaces.Feedable;

public class Lion extends Animal implements Feedable {

//    Attribute

    public Lion(String name, int age) {
        super(name, age);
    }

//    Method

 @Override
 public void makeSound() {
     System.out.println("Roar");
 }


 @Override
    public void feed() {
        System.out.println(getName() + " is eating meat");
 }

}

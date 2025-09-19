import entities.Animal;
import entities.Lion;
import entities.Parrot;
import entities.Snake;
import interfaces.Feedable;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[5];
        animals[0] = new Lion("Simba", 5);
        animals[1] = new Lion("Mufasa", 2);
        animals[2] = new Parrot("Fully", 3);
        animals[3] = new Parrot("Tutu", 1);
        animals[4] = new Snake("Black", 8);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Number 1 = Noise of Animals:");
            System.out.println("Number 2 = Feeding Animals:");
            System.out.println("Number 0 = Exit:");
            int option = sc.nextInt();

            if (option == 0) {
                System.out.println("Exit");
                break;
            } else if (option == 1) { // Make sound
                for (Animal animal : animals) {
                    animal.makeSound();  // Assuming Animal has makeSound()
                }
            } else if (option == 2) { // Feed animals
                for (Animal animal : animals) {
                    if (animal instanceof Feedable) {
                        ((Feedable) animal).feed();
                    } else {
                        System.out.println(animal.getName() + " cannot be fed.");
                    }
                }
            } else {
                System.out.println("Invalid Input");
            }
        }

        sc.close();
    }
}
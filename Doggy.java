
class Dog {

    String name;
    int age;
    String breed;

    void bark() {
        System.out.println(name + " is barking");
    }

    void spin() {
        System.out.println(name + " is spinning");
    }

    void run() {
        System.out.println(name + " is running");
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
    }
}

public class Doggy{

    public static void main(String[] args) {

        Dog dog1 = new Dog();

        dog1.name = "Tommy";
        dog1.age = 3;
        dog1.breed = "German Shepherd";

        dog1.displayInfo();

        System.out.println();

        dog1.bark();
        dog1.spin();
        dog1.run();
    }
}


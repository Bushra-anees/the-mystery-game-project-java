# the-mystery-game-project-java
import java.util.ArrayList;
import java.util.Scanner;

abstract class Person {

    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Encapsulation: Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Abstract methods
    public abstract void introduce();

    public abstract String interview();

}

abstract class SchoolCharacter extends Person {

    private String role;

    public SchoolCharacter(String name, int age, String role) {
        super(name, age);
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}

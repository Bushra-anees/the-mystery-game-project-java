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

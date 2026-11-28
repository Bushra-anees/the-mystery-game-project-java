class Watchman extends SchoolCharacter {

    public Watchman(String name, int age) {
        super(name, age, "Watchman");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", the watchman.");
    }

    @Override
    public String interview() {
        return "I locked the main gate at 5 PM.";
    }
}

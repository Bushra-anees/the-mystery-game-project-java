class Teacher extends SchoolCharacter {

    public Teacher(String name, int age) {
        super(name, age, "Teacher");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", a teacher.");
    }

    @Override
    public String interview() {
        return "I saw Emma near the library yesterday.";
    }
}

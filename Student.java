class Student extends SchoolCharacter {

    public Student(String name, int age) {
        super(name, age, "Student");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", a student.");
    }

    @Override
    public String interview() {

        if (getName().equals("Ali")) {
            return "I was studying in my classroom.";
        }

        if (getName().equals("Sara")) {
            return "I saw someone going towards the library.";
        }

        return "I was playing in the school ground.";
    }
}

class Librarian extends SchoolCharacter {

    public Librarian(String name, int age) {
        super(name, age, "Librarian");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", the librarian.");
    }

    @Override
    public String interview() {
        return "I know something about the golden key.";
    }
}

class Detective extends SchoolCharacter {

    private ArrayList<Clue> clues;

    public Detective(String name, int age) {
        super(name, age, "Detective");
        clues = new ArrayList<>();
    }

    @Override
    public void introduce() {
        System.out.println("I am Detective " + getName() + ".");
    }

    @Override
    public String interview() {
        return "I am here to solve the mystery!";
    }

    public void collectClue(Clue clue) {

        if (!clues.contains(clue)) {
            clues.add(clue);
            System.out.println("\nClue collected: " + clue.getDescription());
        } else {
            System.out.println("\nYou already collected this clue!");
        }
    }

    public void showClues() {

        System.out.println("\n========== COLLECTED CLUES ==========");

        if (clues.isEmpty()) {
            System.out.println("No clues collected yet.");
        }

        for (Clue clue : clues) {
            clue.displayClue();
        }

        System.out.println("Total clues: " + clues.size());
    }

    public int getClueCount() {
        return clues.size();
    }
}

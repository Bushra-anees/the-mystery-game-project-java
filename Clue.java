public class Clue {

    private String description;

    public Clue(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void displayClue() {
        System.out.println("- " + description);
    }
}

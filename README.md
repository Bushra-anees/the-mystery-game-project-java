# The Secret Letter - Java OOP Detective Game

A console-based mystery game built in Java using Object-Oriented Programming concepts.

A mysterious letter was found and the golden key is missing. As Detective Alex, interview the suspects, collect clues, and find out who wrote the secret letter.

## Team Members
- Manahil Shakeel - [GitHub](https://github.com/manahilshakeel100-gif)
- Bushra Anees - [GitHub](https://github.com/Bushra-anees)

## OOP Concepts Used
- **Abstraction:** `Person` is an abstract class with abstract methods `introduce()` and `interview()`
- **Inheritance:** `Person` -> `SchoolCharacter` -> `Student`, `Teacher`, `Librarian`, `Watchman`, `Detective`
- **Polymorphism:** each character overrides `introduce()` and `interview()` in its own way
- **Encapsulation:** private fields with getter methods

## Classes
| Class | Description |
|-------|-------------|
| `Person` | Abstract parent class (name, age) |
| `SchoolCharacter` | Adds a role to every character |
| `Student`, `Teacher`, `Librarian`, `Watchman` | The suspects |
| `Detective` | The player, collects and stores clues |
| `Clue` | Holds clue description |
| `Main` | Game menu and logic |

## How to Play
1. Interview all six suspects
2. Collect all three clues
3. Make your final accusation

## How to Run
```
javac *.java
java Main
```

## Output
![Output](output.png)

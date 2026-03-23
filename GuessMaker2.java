//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.ArrayList;
import java.util.Scanner;

class GuessMaker2 {
    private ArrayList<Celebrity> people = new ArrayList();
    private int currentPerson = 0;
    private Scanner input;

    public GuessMaker2() {
        this.input = new Scanner(System.in);
    }

    public void addPerson(Celebrity person) {
        this.people.add(person);
    }

    public void startGame() {
        System.out.println("Welcome to the birthday guessing game!");

        while(true) {
            Celebrity current = (Celebrity)this.people.get(this.currentPerson);
            System.out.println(current.welcomeMessage());
            boolean keepGuessing = true;

            while(keepGuessing) {
                System.out.print("Enter your guess for their birthday (DD/MM/YYYY) or type 'quit' to exit: ");
                String guess = this.input.next();
                if (guess.equals("quit")) {
                    System.out.println("Thanks for playing!");
                    return;
                }

                if (current.check(guess)) {
                    System.out.println(current.successMessage());
                    break;
                }
            }

            if (this.currentPerson + 1 >= this.people.size()) {
                System.out.println("You beat the game! Thanks for playing!");
                return;
            }

            ++this.currentPerson;
        }
    }
}


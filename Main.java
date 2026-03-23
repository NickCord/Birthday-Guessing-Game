//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Date;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Politician trudeau = new Politician("Justin Trudeau", new Date(71, 11, 25), "Canada", 3, "Liberal");
        Player ronaldo = new Player("Leo Messi", new Date(86, 5, 24), "Argentina", 2, "Soccer", "Barcelona");
        Politician pierre = new Politician("Pierre Poilievre", new Date(79, 5, 3), "Canada", 1, "Conservative");
        GuessMaker2 gm = new GuessMaker2();
        gm.addPerson(trudeau);
        gm.addPerson(ronaldo);
        gm.addPerson(pierre);
        gm.startGame();
    }
}


//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Date;

class Player extends Celebrity {
    String game;
    String team;

    public Player(String name, Date birthday, String country, int difficulty, String game, String team) {
        super(name, birthday, country, difficulty);
        this.game = game;
        this.team = team;
    }

    public String personType() {
        return "player";
    }

    public Player clone() {
        return new Player(this.name, this.birthday, this.country, this.difficulty, this.game, this.team);
    }

    public String toString() {
        return super.toString() + " is a Player of Team " + this.team;
    }
}


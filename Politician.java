//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Date;

class Politician extends Celebrity {
    String party;

    public Politician(String name, Date birthday, String country, int difficulty, String party) {
        super(name, birthday, country, difficulty);
        this.party = party;
    }

    public String personType() {
        return "politician";
    }

    public Politician clone() {
        return new Politician(this.name, this.birthday, this.country, this.difficulty, this.party);
    }

    public String toString() {
        return super.toString() + " is a member of Party " + this.party;
    }
}


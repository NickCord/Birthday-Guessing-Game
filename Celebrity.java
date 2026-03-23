//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Date;

abstract class Celebrity {
    String name;
    Date birthday;
    String country;
    int difficulty;

    public Celebrity(String name, Date birthday, String country, int difficulty) {
        this.name = name;
        this.birthday = birthday;
        this.country = country;
        this.difficulty = difficulty;
    }

    public abstract String personType();

    public abstract Celebrity clone();

    public String welcomeMessage() {
        return "Welcome! Guess the birthday of " + this.personType() + " named " + this.name + ".";
    }

    public String successMessage() {
        return "Wow! You are able to successfully guess the birthday of " + this.toString();
    }

    public String toString() {
        return this.name + " from " + this.country;
    }

    public boolean check(String guess) {
        String[] answers = guess.split("/");
        int[] correct = new int[]{this.birthday.getDate(), this.birthday.getMonth() + 1, this.birthday.getYear() + 1900};
        int[] intAnswers = new int[]{Integer.parseInt(answers[0]), Integer.parseInt(answers[1]), Integer.parseInt(answers[2])};
        if (intAnswers[0] > 0 && intAnswers[0] <= 31 && intAnswers[1] > 0 && intAnswers[1] <= 12 && intAnswers[2] >= 0) {
            for(int i = 2; i >= 0; --i) {
                if (intAnswers[i] > correct[i]) {
                    if (3 - i <= this.difficulty) {
                        System.out.println("Try an earlier date");
                    } else {
                        System.out.println("Answer is wrong");
                    }

                    return false;
                }

                if (intAnswers[i] < correct[i]) {
                    if (3 - i <= this.difficulty) {
                        System.out.println("Try a later date");
                    } else {
                        System.out.println("Answer is wrong");
                    }

                    return false;
                }
            }

            return true;
        } else {
            System.out.println("Date given is not a proper date");
            return false;
        }
    }
}


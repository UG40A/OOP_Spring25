import java.util.Vector;

enum Gender {
    B,
    G,
}

class Person {

    public Gender gender;

    public Person(Gender gender) {
        this.gender = gender;
    }

    public String toString() {
        return gender.toString();
    }
}

public class DragonLunch {

    private Vector<Person> kidnapped = new Vector<>(); //

    public void kidnap(Person p) {
        kidnapped.add(p);
    }

    public boolean eatable() {
        int boysWaiting = 0;
        int peopleLeft = 0;

        for (Person p : kidnapped) {
            if (p.gender == Gender.B) {
                boysWaiting++;
            } else if (p.gender == Gender.G) {
                if (boysWaiting > 0) {
                    boysWaiting--;
                } else {
                    peopleLeft++;
                }
            }
        }

        peopleLeft += boysWaiting;
        return peopleLeft > 0;
    }
}

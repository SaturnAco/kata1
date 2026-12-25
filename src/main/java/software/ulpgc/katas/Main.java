package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person person = new Person("TuNombre", LocalDate.of(2005, 1, 15));
        System.out.println(person.name() + " tiene " + person.age() + " años");
    }
}
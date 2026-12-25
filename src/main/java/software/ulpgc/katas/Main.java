package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Student person = new Student("TuNombre", LocalDate.of(2005, 1, 15));
        System.out.println(person.name() + " tiene " + person.age() + " años");
    }
}
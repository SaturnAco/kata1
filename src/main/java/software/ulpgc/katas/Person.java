package software.ulpgc.katas;

import java.time.LocalDate;
import java.util.Objects;

public record Person(String name, LocalDate birthday) {

    public static final double days_per_year = 365.25;

    public Person {
        Objects.requireNonNull(name);
        Objects.requireNonNull(birthday);
    }

    public int age() {
        return toYears(LocalDate.now().toEpochDay() - birthday.toEpochDay());
    }

    private int toYears(long days) {
        return (int) (days / days_per_year);
    }

}

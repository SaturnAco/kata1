package software.ulpgc.katas;

import java.time.LocalDate;
import java.util.Objects;

public record Student(String name, LocalDate birthday) {

    public static final double DAYS_PER_YEAR = 365.25;

    public Student {
        Objects.requireNonNull(name);
        Objects.requireNonNull(birthday);
    }

    public int age() {
        return toYears(LocalDate.now().toEpochDay() - birthday.toEpochDay());
    }

    private int toYears(long days) {
        return (int) (days / DAYS_PER_YEAR);
    }

}

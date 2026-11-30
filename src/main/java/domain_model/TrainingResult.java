package domain_model;

import java.time.Duration;
import java.time.LocalDate;

public class TrainingResult extends Result {

    public TrainingResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) {
        super(swimmer, discipline, time, date);
    }
}

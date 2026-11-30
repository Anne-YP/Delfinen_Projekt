package domain_model;

import java.time.Duration;
import java.time.LocalDate;

public class TrainingResult {
    private CompetitiveSwimmer swimmer;
    private Discipline discipline;
    private Duration time;
    private LocalDate date;

    public TrainingResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) {
        this.swimmer = swimmer;
        this.discipline = discipline;
        this.time = time;
        this.date = date;
    }
}

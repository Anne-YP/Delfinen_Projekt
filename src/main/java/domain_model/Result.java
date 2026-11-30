package domain_model;

import java.time.Duration;
import java.time.LocalDate;

public abstract class Result {
    private CompetitiveSwimmer swimmer;
    private Discipline discipline;
    private Duration time;
    private LocalDate date;

    public Result(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) {
        this.swimmer = swimmer;
        this.discipline = discipline;
        this.time = time;
        this.date = date;
    }

    public CompetitiveSwimmer getSwimmer() {
        return swimmer;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public Duration getTime() {
        return time;
    }

    public LocalDate getDate() {
        return date;
    }
}


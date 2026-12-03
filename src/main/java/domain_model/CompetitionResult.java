package domain_model;

import java.time.Duration;
import java.time.LocalDate;

public class CompetitionResult extends Result {
    private Competition competition;
    private int placement;

    public CompetitionResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, Competition competition, int placement) {
        super(swimmer, discipline, time, competition.getCompetitionDate());
        this.competition = competition;
        this.placement = placement;
    }

    public String getCompetitionName() {
        return competition.getCompetitionName();
    }
}

package domain_model;

import java.time.Duration;

public class CompetitionResult extends Result {
    private Competition competition;
    private int ranking;

    public CompetitionResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, Competition competition, int ranking) {
        super(swimmer, discipline, time, competition.getCompetitionDate());
        this.competition = competition;
        this.ranking = ranking;
    }

    public String getCompetitionName() {
        return competition.getCompetitionName();
    }

    public int getRanking() {
        return ranking;
    }
}

package domain_model;

import java.time.Duration;
import java.time.LocalDate;

public class TournamentResult extends Result {
    private String tournamentName;
    private int placement;

    public TournamentResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date, String tournamentName, int placement) {
        super(swimmer, discipline, time, date);
        this.tournamentName = tournamentName;
        this.placement = placement;
    }
}

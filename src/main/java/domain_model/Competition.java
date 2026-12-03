package domain_model;

import java.time.LocalDate;

public class Competition {
    private String competitionName;
    private LocalDate competitionDate;

    public Competition(String competitionName, LocalDate competitionDate) {
        this.competitionName = competitionName.trim();
        this.competitionDate = competitionDate;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public LocalDate getCompetitionDate() {
        return competitionDate;
    }
}

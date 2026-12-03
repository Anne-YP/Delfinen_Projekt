package domain_model;

import datasource.FileHandler;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitionAdministration {
    private final MemberAdministration memberAdministration;
    private final FileHandler fileHandler;
    private ArrayList<Competition> competitions;
    private ArrayList<CompetitionResult> competitionResults;

    public CompetitionAdministration(MemberAdministration memberAdministration, FileHandler fileHandler) {
        this.memberAdministration = memberAdministration;
        this.fileHandler = fileHandler;
        this.competitionResults = new ArrayList<>();
        this.competitions = new ArrayList<>();
    }

    // Finder stævnet, hvis det allerede findes
    // Opretter stævnet, hvis det ikke findes
    // Returnerer stævneobjektet

    public Competition getOrCreateCompetition(String name, LocalDate date) {
        for (Competition competition : competitions) {
            if (competition.getCompetitionName().equalsIgnoreCase(name.trim()) && competition.getCompetitionDate().equals(date)) {
                return competition;
            }
        }
        Competition newCompetition = new Competition(name, date);
        competitions.add(newCompetition);
        return newCompetition;
    }

    public ArrayList<Competition> getCompetitions() {
        return competitions;
    }

    public void registerCompetitionResult(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, Competition competition, int placement) throws FileNotFoundException {
        CompetitionResult result = new CompetitionResult(swimmer, discipline, time, competition, placement);
        competitionResults.add(result);
        fileHandler.saveCompetitionResults(competitionResults);
    }

    public void loadCompetitionResults() {
        try {
            competitionResults = fileHandler.loadCompetitionResults(memberAdministration.getMembers(), competitions);
        } catch (FileNotFoundException e) {
            competitionResults = new ArrayList<>();
        }
    }

    public ArrayList<CompetitionResult> getCompetitionResults(CompetitiveSwimmer swimmer) {
        ArrayList<CompetitionResult> swimmerResult = new ArrayList<>();

        // Vi bruger klassens competitionResults-attribut, som indeholder ALLE registrerede stævneresultater
        for (CompetitionResult result : competitionResults) {
            if (result.getSwimmer().equals(swimmer)) {
                swimmerResult.add(result);
            }
        }
        return swimmerResult;
    }
}

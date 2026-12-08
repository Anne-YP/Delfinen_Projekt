package domain_model;

import datasource.FileHandler;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class TrainingAdministration {
    private final FileHandler fileHandler;
    private final MemberAdministration memberAdministration;
    private ArrayList<TrainingResult> trainingResults;

    public TrainingAdministration(MemberAdministration memberAdministration, FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.memberAdministration = memberAdministration;
        this.trainingResults = new ArrayList<>();
    }

    public ArrayList<Member> getTrainingTeams(AgeGroup ageGroup) {
        ArrayList<Member> members = memberAdministration.getMembers();
        ArrayList<Member> teamMembers = new ArrayList<>();

        for (Member member : members) {
            if (member.getAgeGroup() == ageGroup) {
                teamMembers.add(member);
            }
        }
        return teamMembers;
    }

    public TrainingResult findBestTrainingResult(CompetitiveSwimmer swimmer, Discipline discipline) {
        TrainingResult bestResult = null;

        for (TrainingResult trainingresult : trainingResults) {
            // Først tjekker vi, om der findes et træningsresultat for valgte svømmer og disciplin
            if (trainingresult.getSwimmer().equals(swimmer) && trainingresult.getDiscipline().equals(discipline)) {

                // Herefter tjekker vi, om der overhovedet findes et træningsresultat. Hvis ikke, er det nye/første det bedste.
                if (bestResult == null) {
                    bestResult = trainingresult;
                }
                // Hvis der findes et resultat, skal vi tjekke, om det nye resultat er bedre. Større end 0 betyder, at første resultat er langsommere end det nye.
                else if (bestResult.getTime().compareTo(trainingresult.getTime()) > 0) {
                    bestResult = trainingresult;
                }
            }
        }
        return bestResult;
    }

    public ArrayList<TrainingResult> findBestResultsForDiscipline(CompetitiveSwimmer swimmer) {
        ArrayList<TrainingResult> bestResults = new ArrayList<>();

        for (Discipline discipline : swimmer.getDisciplines()) {
            TrainingResult result = findBestTrainingResult(swimmer, discipline);

            if (result != null) {
                bestResults.add(result);
            }
        }
        return bestResults;
    }

    // Metoden returnerer true hvis den nye tid er bedre end en foregående tid, og false hvis ikke.
    public boolean registerTrainingTime(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) throws FileNotFoundException {
        TrainingResult newResult = new TrainingResult(swimmer, discipline, time, date);
        TrainingResult bestResult = findBestTrainingResult(swimmer, discipline);

        boolean isNewBestTime;

        // Først tester vi, om der overhovedet er et tidligere resultat.
        if (bestResult == null) {
            isNewBestTime = true;

            // Ellers tester vi, om det nye resultat er bedre end det gamle bedste resultat.
        } else if (bestResult.getTime().compareTo(newResult.getTime()) > 0) {
            isNewBestTime = true;

            // Hvis ikke, tilføjes det nye resultat, men det gamle resultat forbliver rekorden.
        } else {
            isNewBestTime = false;
        }
        trainingResults.add(newResult);
        fileHandler.saveTrainingResults(trainingResults);
        return isNewBestTime;
    }

    public void loadTrainingResults() {
        try {
            trainingResults = fileHandler.loadTrainingResults(memberAdministration.getMembers());
        } catch (FileNotFoundException e) {
            trainingResults = new ArrayList<>();
        }
    }

    public ArrayList<TrainingResult> getTopFiveResults(Discipline discipline, AgeGroup agegroup) {
        // Først henter vi alle medlemmer fra den angivne aldersgruppe:
        ArrayList<Member> members = getTrainingTeams(agegroup);

        // Vi opretter en tom arraylist til de bedste resultater:
        ArrayList<TrainingResult> bestResults = new ArrayList<>();

        // Er der ingen medlemmer, opretter vi en tom liste:
        if (members.isEmpty()) {
            return new ArrayList<>();
        }

        // Så gennemløber vi listen og finder dem, som er konkurrencesvømmere og deltager i den specifikke disciplin.
        // Herefter tilføjer vi deres bedste træningstid for disciplinen til listen.
        for (Member member : members) {
            if (member instanceof CompetitiveSwimmer swimmer) {
                if (swimmer.getDisciplines().contains(discipline)) {
                    TrainingResult best = findBestTrainingResult(swimmer, discipline);

                    // Er resultatet ændre end fem måneder, tilføjes det ikke til listen.
                    if (best == null || isResultOlderThanFiveMonths(best)) {
                        continue;
                    }
                        bestResults.add(best);
                }
            }
        }

        // Så sorterer vi resultaterne efter tid (hurtigste først).
        // Result::getTime henter getTime() fra hvert resultat,
        // så Comparator kan sammenligne deres tider (comparing).
        // Result::getTime er bare en kortere måde at skrive "result -> result.getTime()" på (method reference).
        // TrainingResult arver fra Result, og getTime() er defineret dér.

        bestResults.sort(Comparator.comparing(Result::getTime));

        // Så undersøger vi om listen indeholder mere end 5 resultater, og fjerner derefter alt fra indeks 5 og frem.
        if (bestResults.size() > 5) {
            bestResults.subList(5, bestResults.size()).clear();
        }

        return bestResults;
    }

    public boolean isResultOlderThanThreeMonths(TrainingResult result) {
        LocalDate threeMonthsAgo = LocalDate.now().minusMonths(3);
        return result.getDate().isBefore(threeMonthsAgo);
    }

    private boolean isResultOlderThanFiveMonths(TrainingResult result) {
        LocalDate fiveMonthsAgo = LocalDate.now().minusMonths(5);
        return result.getDate().isBefore(fiveMonthsAgo);
    }
}
package domain_model;

import datasource.FileHandler;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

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

    // Metoden returnerer true hvis den nye tid er bedre end en foregående tid, og false hvis ikke.
    public boolean registerTrainingTime(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) {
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
        return isNewBestTime;
    }
}

/* METODER:
1. Vis oversigt over junior- og seniorhold (konkurrencesvømmere og discipliner)

Eksempel:
Medlem 1003 - Hanne Petersen
Konkurrencesvømmer
Discipliner: Rygcrawl, Brystsvømning

Medlem 1024 - Michael Svendsen
Motionist

2. Registrer træningstid for konkurrencesvømmere i disciplin m. dato
3. Registrer stævneresultater for konkurrencesvømmer
4. Se top 5 i discipliner for hvv. juniorer og seniorer
 */
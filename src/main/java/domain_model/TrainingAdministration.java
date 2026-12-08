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
            if (trainingresult.getSwimmer().equals(swimmer) && trainingresult.getDiscipline().equals(discipline)) {
                if (bestResult == null) {
                    bestResult = trainingresult;
                }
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

    public boolean registerTrainingTime(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) throws FileNotFoundException {
        TrainingResult newResult = new TrainingResult(swimmer, discipline, time, date);
        TrainingResult bestResult = findBestTrainingResult(swimmer, discipline);

        boolean isNewBestTime;
        if (bestResult == null) {
            isNewBestTime = true;

        } else if (bestResult.getTime().compareTo(newResult.getTime()) > 0) {
            isNewBestTime = true;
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
        ArrayList<Member> members = getTrainingTeams(agegroup);

        ArrayList<TrainingResult> bestResults = new ArrayList<>();

        if (members.isEmpty()) {
            return new ArrayList<>();
        }
        for (Member member : members) {
            if (member instanceof CompetitiveSwimmer swimmer) {
                if (swimmer.getDisciplines().contains(discipline)) {
                    TrainingResult best = findBestTrainingResult(swimmer, discipline);

                    if (best == null || isResultOlderThanFiveMonths(best)) {
                        continue;
                    }
                        bestResults.add(best);
                }
            }
        }

        bestResults.sort(Comparator.comparing(Result::getTime));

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
package domain_model;

import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitiveSwimmer extends Member{
private ArrayList<Discipline> disciplines;

    public CompetitiveSwimmer(String name, LocalDate dateOfBirth, int memberId, boolean isActive, boolean isCompetitive, ArrayList<Discipline> disciplines, int trainingResult) {
        super(name, dateOfBirth, memberId, isActive, isCompetitive);
        this.disciplines = disciplines;
    }

    public CompetitiveSwimmer(String name, LocalDate dateOfBirth, int memberId, boolean isActive,
                              boolean isCompetitive, boolean quotaPaid, ArrayList<Discipline> disciplines,
                              int trainingResult) {
        super(name, dateOfBirth, memberId, isActive, isCompetitive, quotaPaid);
        this.disciplines = disciplines;
    }

    public ArrayList<Discipline> getDisciplines() {
        return disciplines;
    }

    public void addDiscipline(Discipline discipline) {
        disciplines.add(discipline);
    }

    @Override
    public String toString(){
        StringBuilder disciplinesText = new StringBuilder();
        for (Discipline discipline : disciplines) {
            disciplinesText.append(discipline).append(", ");
        }
        if (!disciplines.isEmpty()) {
            disciplinesText.delete(
                    disciplinesText.length() - 2,
                    disciplinesText.length());
        }
        return super.toString() + "\nDiscipliner: " + disciplinesText;
    }
}

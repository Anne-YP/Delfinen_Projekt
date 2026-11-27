package controller;

import domain_model.*;

import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;

import userinterface.UserInterface;

public class Controller {
    private MemberAdministration memberAdministration;
    private QuotaAdministration quotaAdministration;
    private TrainingAdministration trainingAdministration;

    public Controller(MemberAdministration memberAdministration, QuotaAdministration quotaAdministration, TrainingAdministration trainingAdministration) {
        this.memberAdministration = memberAdministration;
        this.quotaAdministration = quotaAdministration;
        this.trainingAdministration = trainingAdministration;
    }

    public void startMenu() {
    }

    public UserRole selectUserRole(int choice) {
        return switch (choice) {
            case 1 -> UserRole.CHAIRMAN;
            case 2 -> UserRole.TREASURER;
            case 3 -> UserRole.COACH;
            default -> throw new IllegalArgumentException("Ugyldigt valg");
        };

    }

    // Add member()
    public void addMember(String name, LocalDate dateOfBirth, boolean isActive, boolean isCompetitive, ArrayList<Discipline> disciplines) throws FileNotFoundException {
        memberAdministration.addMember(name, dateOfBirth, isActive, isCompetitive, disciplines);
    }

    public ArrayList<Member> getMembers() {
        return memberAdministration.getMembers();
    }

    public void loadMembers() throws FileNotFoundException {
        memberAdministration.loadMembers();
    }

    public ArrayList<Member> getTrainingTeams(AgeGroup ageGroup) {
        return trainingAdministration.getTrainingTeams(ageGroup);
    }
}

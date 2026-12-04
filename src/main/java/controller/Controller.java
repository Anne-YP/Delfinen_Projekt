package controller;

import domain_model.*;

import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import userinterface.UserInterface;

public class Controller {
    private MemberAdministration memberAdministration;
    private QuotaAdministration quotaAdministration;
    private TrainingAdministration trainingAdministration;

    boolean changed;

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

    public ArrayList<Member> searchMembers(String searchText) {
        return memberAdministration.searchMembers(searchText);
    }

    public boolean deleteMember(Member member) {
        changed = true;
        return memberAdministration.deleteMember(member);
    }

    public boolean editMember(Member member, String name, LocalDate dateOfBirth, boolean isActive, boolean isCompetitive) {
        changed = true;
        return memberAdministration.editMember(member, name, dateOfBirth, isActive, isCompetitive);
    }

    public int calculateTotalExpectedIncome() {
        return quotaAdministration.calculateTotalExpectedIncome(memberAdministration.getMembers());
    }

    public ArrayList<Member> getMembersInArrears() {
        return quotaAdministration.getMembersInArrears(memberAdministration.getMembers());
    }

    public int calculateQuota(int memberId) {
        Member member = memberAdministration.findMemberById(memberId);
        return quotaAdministration.calculateQuota(member);
    }

    public Member findMemberById(int memberId) {
        return memberAdministration.findMemberById(memberId);
    }

    public boolean registerPayment(Member member) {
        return memberAdministration.registerPayment(member);
    }

    public void loadMembers() throws FileNotFoundException {
        memberAdministration.loadMembers();
    }

    public ArrayList<Member> getTrainingTeams(AgeGroup ageGroup) {
        return trainingAdministration.getTrainingTeams(ageGroup);
    }

    public boolean registerTrainingTime(CompetitiveSwimmer swimmer, Discipline discipline, Duration time, LocalDate date) throws FileNotFoundException {
        return trainingAdministration.registerTrainingTime(swimmer, discipline, time, date);
    }

    public void loadTrainingResult() throws FileNotFoundException {
        trainingAdministration.loadTrainingResults();
    }
}

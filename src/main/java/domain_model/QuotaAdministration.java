package domain_model;

import datasource.FileHandler;

import java.util.ArrayList;

public class QuotaAdministration {
    private FileHandler fileHandler;

    public QuotaAdministration (FileHandler filehandler) {
        this.fileHandler = filehandler;
    }

    public int calculateQuota (Member member) {

        if (!member.isActive()) {
            return Quota.PASSIVE_MEMBER;
        }

        if (member.getAgeGroup() == AgeGroup.JUNIOR) {
            return Quota.JUNIOR_MEMBER;
        }

        if (member.getAge() >= 60) {
            return Quota.SENIOR_MEMBER * Quota.SENIOR_DISCOUNT_PERCENT / 100;
        }

        return Quota.SENIOR_MEMBER;
    }

    public int calculateTotalExpectedIncome(ArrayList<Member> members) {

        int totalIncome = 0;

        for (Member member : members) {
            totalIncome += calculateQuota(member);
        }

        return totalIncome;
    }

    public ArrayList<Member> getMembersInArrears(ArrayList<Member> members) {

        ArrayList<Member> membersInArrears = new ArrayList<>();

        for(Member member : members) {
            if(!member.isQuotaPaid()) {
                membersInArrears.add(member);
            }
        }

        return membersInArrears;
    }

    public int calculationTotalArrears(ArrayList<Member> members) {

        int totalArrears = 0;

        for(Member member : members) {
            if(!member.isQuotaPaid()) {
                totalArrears += calculateQuota(member);
            }
        }

        return totalArrears;
    }

    public int calculateTotalPaidQuota(ArrayList<Member> members) {

        int totalPaid = 0;

        for(Member member : members) {
            if(member.isQuotaPaid()) {
                totalPaid += calculateQuota(member);
            }
        }

        return totalPaid;
    }
}

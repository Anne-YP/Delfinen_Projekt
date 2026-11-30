package domain_model;

import java.time.LocalDate;
import java.util.ArrayList;

public class MemberAdministration {
    private ArrayList<Member> members;
    private int nextMemberId;

    //US3: Tilddel medlemsnummer automatisk
    public MemberAdministration() {
        members = new ArrayList<>();
        nextMemberId = 1000;
    }

    public void addMember(String name, LocalDate dateOfBirth, boolean isActive, boolean isCompetitive, ArrayList<Discipline> disciplines) {
        Member member;
        if (isCompetitive) {
            member = new CompetitiveSwimmer(name, dateOfBirth, nextMemberId, isActive, isCompetitive, disciplines, 0);

        }
        else {
            member = new Member(name, dateOfBirth, nextMemberId, isActive, isCompetitive);
        }
        members.add(member);
        nextMemberId++;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public ArrayList<Member> searchMembers(String searchtext) {
        ArrayList<Member> matches = new ArrayList<>();
        String text = searchtext.toLowerCase();
        for (Member member : members) {
            if (member.getName().toLowerCase().contains(text)) {
                matches.add(member);
            }
        }
        return matches;
    }

    public boolean deleteMember(Member member) {
        return members.remove(member);
    }

    public boolean editMember(Member member, String name, LocalDate dateOfBirth, boolean isActive, boolean isCompetitive) {
        if (!members.contains(member)) {
            return false;
        }
        member.setName(name);
        member.setDateOfBirth(dateOfBirth);
        member.setActive(isActive);
        member.setCompetitive(isCompetitive);
        return true;
    }

    public boolean registerPayment(Member member) {
        if(member.isQuotaPaid()) {
            return false;
        }

        member.setQuotaPaid(true);
        return true;
    }

    public Member findMemberById(int memberId) {

        for(Member member : members) {
            if(member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }
}


/* METODER:
1. Opret medlem (+ tildel medlemsform, hold og evt. disciplin)
    1.5 Opret konkurrencesvømmer
        1.75 Tildel træningstid og stævneresultat
2. Rediger medlem
3. Slet medlem
4. Se medlemsoversigt
5. Se medlems kontingent
6. Registrer medlemsbetaling
 */
package domain_model;

import datasource.FileHandler;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

public class MemberAdministration {
    private ArrayList<Member> members;
    private int nextMemberId;
    private FileHandler fileHandler;

    //US3: Tildel medlemsnummer automatisk
    public MemberAdministration(FileHandler fileHandler) {
        members = new ArrayList<>();
        nextMemberId = 1000;
        this.fileHandler = fileHandler;
    }

    public void addMember(String name, LocalDate dateOfBirth, boolean isActive, boolean isCompetitive, ArrayList<Discipline> disciplines) throws FileNotFoundException {
        Member member;
        if (isCompetitive) {
            member = new CompetitiveSwimmer(name, dateOfBirth, nextMemberId, isActive, isCompetitive, disciplines, 0);
        } else {
            member = new Member(name, dateOfBirth, nextMemberId, isActive, isCompetitive);
        }
        members.add(member);
        nextMemberId++;

        fileHandler.saveMembers(members);
    }

    public ArrayList<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public void loadMembers() {
        // I tilfælde af at listen er tom, fx ved første opstart, skal programmet ikke gå ned.
        try {
            members = fileHandler.loadMembers();
        } catch (FileNotFoundException e) {
            members = new ArrayList<>();
        }

        int highestID = 999;

        for (Member member : members) {
            if (member.getMemberId() > highestID) {
                highestID = member.getMemberId();
            }
        }
        nextMemberId = highestID + 1;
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

    public boolean registerPayment(Member member) throws FileNotFoundException {
        if(member.isQuotaPaid()) {
            return false;
        }

        member.setQuotaPaid(true);
        fileHandler.saveMembers(members);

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
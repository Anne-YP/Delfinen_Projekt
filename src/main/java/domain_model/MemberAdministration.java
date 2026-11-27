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

    /* Ved ikke om vi også skal bruge den her:
    public void addMember(Member member) {
    members.add(member);
    }
     */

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
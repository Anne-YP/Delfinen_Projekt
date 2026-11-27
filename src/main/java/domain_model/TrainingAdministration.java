package domain_model;

import datasource.FileHandler;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class TrainingAdministration {
    private final FileHandler fileHandler;
    private final MemberAdministration memberAdministration;

    public TrainingAdministration(MemberAdministration memberAdministration, FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.memberAdministration = memberAdministration;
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
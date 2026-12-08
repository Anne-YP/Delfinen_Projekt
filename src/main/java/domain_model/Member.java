package domain_model;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Member {
    private String name;
    private LocalDate dateOfBirth;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private int memberId;
    private boolean isActive;
    private boolean isCompetitive;
    private AgeGroup ageGroup;
    private boolean quotaPaid;

    public Member(String name, LocalDate dateOfBirth, int memberId, boolean isActive, boolean isCompetitive) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.memberId = memberId;
        this.isActive = isActive;
        this.isCompetitive = isCompetitive;
        this.ageGroup = calculateAgeGroup(dateOfBirth);
        this.quotaPaid = false;
    }

    public Member (String name, LocalDate dateOfBirth, int memberId, boolean isActive, boolean isCompetitive,
                   boolean quotaPaid) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.memberId = memberId;
        this.isActive = isActive;
        this.isCompetitive = isCompetitive;
        this.ageGroup = calculateAgeGroup(dateOfBirth);
        this.quotaPaid = quotaPaid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Navn må ikke være tom.");
        }
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fødselsdatoen kan ikke ligge i fremtiden.");
        }
        if (dateOfBirth.isBefore(LocalDate.now().minusYears(100))) {
            throw new IllegalArgumentException("Ugyldig alder.");
        }
        this.dateOfBirth = dateOfBirth;
        this.ageGroup = calculateAgeGroup(dateOfBirth);
    }

    public int getMemberId() {
        return memberId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isCompetitive() {
        return isCompetitive;
    }

    public void setCompetitive(boolean competitive) {
        isCompetitive = competitive;
    }

    public boolean isQuotaPaid() {
        return quotaPaid;
    }

    public void setQuotaPaid(boolean quotaPaid) {
        this.quotaPaid = quotaPaid;
    }

    public AgeGroup getAgeGroup() {
        return ageGroup;
    }

    public int getAge() {
      return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    public AgeGroup calculateAgeGroup(LocalDate dateOfBirth) {
        Period period = Period.between(dateOfBirth, LocalDate.now());
        int age = period.getYears();
        AgeGroup ageGroup;
        if (age < 18) {
            return AgeGroup.JUNIOR;
        } else {
            return AgeGroup.SENIOR;
        }
    }

    @Override
    public String toString() {
        String ActiveMemberText = isActive ? "Aktiv" : "Passiv";
        String CompetitiveMemberText = isCompetitive ? "Ja" : "Nej";
        return "Navn: " + name
                + "\nFødselsdato: " + dateOfBirth.format(formatter) + " (" + getAge() + " år)"
                + "\nMedlemsnummer: " + memberId
                + "\nAktiv/Passiv: " + ActiveMemberText
                + "\nKonkurrencesvømmer: " + CompetitiveMemberText
                + "\nHoldtype: " + ageGroup;
    }
}

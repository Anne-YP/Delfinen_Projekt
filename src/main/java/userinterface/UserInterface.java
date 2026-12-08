package userinterface;

import controller.Controller;
import domain_model.*;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Controller controller;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu");

    public UserInterface(Controller controller) {
        this.controller = controller;
    }

    public void showStartMenu() {
        boolean isRunning = true;

        // loadMembers(); --> Vi skal bruge den her til fileHandler

        while (isRunning) {
            System.out.println("==================================================");
            System.out.println("= Velkommen til Delfinens administrative system! =");
            System.out.println("==================================================");


            // readInt er en metode længere nede, som håndterer brugerinput
            int choice = readInt("\nVælg brugerrolle:\n" +
                    "1. Formand\n" +
                    "2. Kasserer\n" +
                    "3. Træner\n" +
                    "0. Afslut\n" +
                    "Valg: ");

            if (choice == 0) {
                isRunning = false;
            } else {
                try {
                    // Opretter en UserRole gennem metoden selectUserRole fra Controller
                    UserRole role = controller.selectUserRole(choice);

                /*
                Switch'en som har ansvar for at sende brugeren til den rigtige menu,
                placerer jeg her i UI i stedet for i Controller, da det er UI's ansvar
                at "styre præsentationen" og vælge, hvilken menu brugeren skal se.
                Controlleren skal derimod håndtere brugerens valg og videresende funktionelle opgaver,
                så vi undgår unødig kobling mellem Controller og UI.
                 */

                    switch (role) {
                        case CHAIRMAN -> chairmanMenu();
                        case TREASURER -> treasurerMenu();
                        case COACH -> coachMenu();
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Ugyldigt valg. Prøv igen.");
                }
            }
        }
        System.out.println("\nProgrammet afsluttes. Farvel.");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt input. Indtast venligst et heltal.\n");
            }
        }
    }

    private void chairmanMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== FORMAND ADMINISTRATION ===");
            System.out.println("1. Opret et medlem"); // med navn, fødselsdato og aktivitetsform, samt svømmehold + herunder konkurrencesvømmer og tilhørende disciplin(er)
            System.out.println("2. Rediger medlem");
            System.out.println("3. Slet medlem");
            System.out.println("4. Se medlemsoversigt"); // med navn, alder, junior/senior, aktivitetsform (passiv, motionist eller konkurrence)
            System.out.println("0. Afslut");

            int chairmanChoice = readInt("\nValg: ");

            switch (chairmanChoice) {
                case 1 -> createMember();
                case 2 -> editMember();
                case 3 -> deleteMember();
                case 4 -> showAllMembers();
                case 0 -> running = false;
                default -> System.out.println("Ugyldigt valg.");
            }
        }
    }

    private void treasurerMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== KASSERER ADMINISTRATION ===");
            System.out.println("1. Se et medlems årlige kontingent");
            System.out.println("2. Registrér betaling");
            System.out.println("3. Se liste over medlemmer i restance"); // med medlemsnummer, navn og det beløb de skylder
            System.out.println("4. Se forventet samlet kontingentindtægt");
            System.out.println("0. Afslut");

            int treasurerChoice = readInt("\nValg: ");

            switch (treasurerChoice) {
                case 1 -> showMemberQuota();
                case 2 -> registerPayment();
                case 3 -> showMembersInArrears();
                case 4 -> showTotalExpectedIncome();
                case 0 -> running = false;
                default -> System.out.println("Ugyldigt valg.");
            }
        }
    }

    private void coachMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== TRÆNER ADMINISTRATION ===");
            System.out.println("1. Se holdoversigt"); // herunder junior eller senior, vis konkurrencesvømmere samt hvilke discipliner de er aktive i
            System.out.println("2. Registrér træningstid"); // for disciplin med dato
            System.out.println("3. Registrér stævneresultat"); // med stævnets navn, dato, disciplin, placering og tid
            System.out.println("4. Se resultater for en bestemt konkurrencesvømmer"); // bedste træningstid i hver disciplin og alle stævneresultater
            System.out.println("5. Se top 5 for disciplin og hold"); // herunder discipliner og junior samt senior
            System.out.println("0. Afslut");

            int coachChoice = readInt("\nValg: ");

            switch (coachChoice) {
                case 1 -> selectTrainingTeam();
                case 2 -> registerTrainingTime();
                case 3 -> registerCompetitionResult();
                case 4 -> showCompetitiveSwimmerResults();
                case 5 -> showTopFiveInDisciplineForTeam();
                case 0 -> running = false;
                default -> System.out.println("Ugyldigt valg.");
            }
        }
    }

    // TODO US1: createmember()
    private void createMember() {
        String name = "";
        while (name.isEmpty()) {
            System.out.println("Indtast navn: ");
            name = scanner.nextLine();

            if (name.isEmpty()) {
                System.out.println("Navn må ikke stå tomt. Indtast navn: ");
            } else if (name.matches("\\d+")) {
                System.out.println("Navn må ikke kun bestå af tal.");
            }
        }

        LocalDate dateOfBirth = null;
        while (dateOfBirth == null) {
            System.out.println("Indtast fødselsdato. (dd-mm-yyyy): ");
            String input = scanner.nextLine();
            try {
                // TJEK OM DATOBEREGNING SKAL REFAKTORERES EFTER OPDATEREDE METODER I MEMBER --> PÅ GRUND AF TESTS
                dateOfBirth = LocalDate.parse(input, formatter);
                if (dateOfBirth.isAfter(LocalDate.now())) {
                    System.out.println("Fødselsdatoen kan ikke ligge i fremtiden.");
                    dateOfBirth = null;
                } else if (dateOfBirth.isBefore(LocalDate.now().minusYears(120))) {
                    System.out.println("Ugyldig datoformat. For høj alder.");
                    dateOfBirth = null;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Ugyldigt datoformat. Brug formatet dd-mm-yyyy.");
            }
        }

        boolean isActive = false;
        boolean validActiveInput = false;
        while (!validActiveInput) {
            System.out.println("Er medlemmet aktivt? (ja/nej): ");
            String activeInput = scanner.nextLine().trim();
            if (activeInput.equalsIgnoreCase("ja") || activeInput.equalsIgnoreCase("j")) {
                isActive = true;
                validActiveInput = true;
            } else if (activeInput.equalsIgnoreCase("nej") || activeInput.equalsIgnoreCase("n")) {
                validActiveInput = true;
            } else {
                System.out.println("Ugyldigt svar. Skriv ja/j eller nej/n");
            }
        }

        ArrayList<Discipline> disciplines = new ArrayList<>();
        boolean isCompetitive = false;
        if (isActive) {
            boolean validCompetitiveInput = false;
            while (!validCompetitiveInput) {
                System.out.println("Er medlemmet konkurrencesvømmer? (ja/nej): ");
                String competitiveInput = scanner.nextLine().trim();
                if (competitiveInput.equalsIgnoreCase("ja") || competitiveInput.equalsIgnoreCase("j")) {
                    isCompetitive = true;
                    validCompetitiveInput = true;
                } else if (competitiveInput.equalsIgnoreCase("nej") || competitiveInput.equalsIgnoreCase("n")) {
                    isCompetitive = false;
                    validCompetitiveInput = true;
                } else {
                    System.out.println("Ugyldigt svar. skriv ja/j eller nej/n.");
                }
            }

            if (isCompetitive) {
                boolean doneSelecting = false;
                while (!doneSelecting) {
                    System.out.println("Vælg discipline(r):");
                    System.out.println("1. Butterfly\n" +
                            "2. Crawl\n" +
                            "3. Rygcrawl\n" +
                            "4. Brystsvømning\n" +
                            "0. Færdig med valg\n" +
                            "9. Fortryd konkurrencesvømmer\n");
                    System.out.print("Valg: ");

                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> {
                            if (!disciplines.contains(Discipline.BUTTERFLY)) {
                                disciplines.add(Discipline.BUTTERFLY);
                            } else {
                                System.out.println("Butterfly er allerede valgt.");
                            }
                        }
                        case 2 -> {
                            if (!disciplines.contains(Discipline.CRAWL)) {
                                disciplines.add(Discipline.CRAWL);
                            } else {
                                System.out.println("Crawl er allerede valgt.");
                            }
                        }
                        case 3 -> {
                            if (!disciplines.contains(Discipline.BACKCRAWL)) {
                                disciplines.add(Discipline.BACKCRAWL);
                            } else {
                                System.out.println("Rygcrawl er allerede valgt.");
                            }
                        }
                        case 4 -> {
                            if (!disciplines.contains(Discipline.CHEST)) {
                                disciplines.add(Discipline.CHEST);
                            } else {
                                System.out.println("Brystsvømning er allerede valgt.");
                            }
                        }
                        case 0 -> {
                            if (disciplines.isEmpty()) {
                                System.out.println("Du skal vælge mindst én disciplin.");
                            } else {
                                doneSelecting = true;
                            }
                        }
                        case 9 -> {
                            isCompetitive = false;
                            disciplines.clear();
                            doneSelecting = true;
                            System.out.println("Konkurrencesvømmer-valget er annulleret.");
                        }
                        default -> System.out.println("Ugyldigt valg.");
                    }
                }
            }
        }
        try {
            controller.addMember(name, dateOfBirth, isActive, isCompetitive, disciplines);
            System.out.println("Medlemmet er blevet oprettet.");
            // TODO tilføj visning af medlemsID
            // System.out.println("Medlemsnummer: ");
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (FileNotFoundException e) {
            System.out.println("Fejl: Medlemmet kunne ikke gemmes.");
        }
    }

    //US4 Se medlemsoversigt
    private void showAllMembers() {
        System.out.println("\n=== Medlemsoversigt ===");

        ArrayList<Member> members = controller.getMembers();
        for (Member m : members) {
            System.out.println(m);
            System.out.println("--------------------------");
        }
        if (members.isEmpty()) {
            System.out.println("Ingen medlemmer oprettet.");

            System.out.println("--------------------------");
        }
    }

    private void editMember() {
        System.out.println("Rediger medlem valgt.\n Indtast navn på det medlem, der skal redigeres:");
        String searchText = scanner.nextLine();
        ArrayList<Member> members = controller.searchMembers(searchText);
        if (members.isEmpty()) {
            System.out.println("Medlem ikke fundet.");
            return;
        }
        System.out.println("Antal medlemmer fundet: " + members.size());
        for (int i = 0; i < members.size(); i++) {
            System.out.println((i + 1) + ". " + members.get(i));
        }
        int choice = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Vælg nummer fra navnelisten. ");
                choice = Integer.parseInt(scanner.nextLine());
                if (choice == 0) {
                    System.out.println("Redigering afbrudt.");
                    return;
                }
                if (choice < 1 || choice > members.size()) {
                    System.out.println("Ugyldigt valg. Vælg numemr fra navnelisten.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt valg. Vælg nummer fra navnelisten.");
            }
        }
        Member selectedMember = members.get(choice - 1);
        String updatedName = selectedMember.getName();
        LocalDate updatedDateOfBirth = selectedMember.getDateOfBirth();
        boolean updatedIsActive = selectedMember.isActive();
        boolean updatedIsCompetitive = selectedMember.isCompetitive();

        System.out.println("Nuværende navn: " + selectedMember.getName());
        System.out.println("Indtast nyt navn (tryk 'Enter' for at beholde navn):");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            updatedName = newName;
        }

        System.out.println("Nuværende fødselsdato: " + selectedMember.getDateOfBirth());
        boolean newDateOfBirthInput = false;
        while (!newDateOfBirthInput) {
            System.out.print("Indtast ny fødselsdato (tryk 'Enter' for at beholde nuværende fødselsdato): ");
            String newDateOfBirthText = scanner.nextLine();
            if (newDateOfBirthText.isEmpty()) {
                newDateOfBirthInput = true;
            } else {
                try {
                    updatedDateOfBirth = LocalDate.parse(newDateOfBirthText, formatter);
                    if (updatedDateOfBirth.isAfter(LocalDate.now())) {
                        System.out.println("Fødselsdato kan ikke ligge i fremtiden.");
                    } else {
                        newDateOfBirthInput = true;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Ugyldigt datoformat. Brug dd-mm-yyyy.");
                }
            }
        }

        System.out.println("Nuværende medlemsstatus: " + (selectedMember.isActive() ? "Aktiv" : "Passiv"));
        boolean validStatusInput = false;
        while (!validStatusInput) {
            System.out.print("Aktivt medlem? (ja/nej, 'Enter' = behold status): ");
            String statusInput = scanner.nextLine();
            if (statusInput.isEmpty()) {
                validStatusInput = true;
            } else if (statusInput.equalsIgnoreCase("ja") || statusInput.equalsIgnoreCase("j")) {
                updatedIsActive = true;
                validStatusInput = true;
            } else if (statusInput.equalsIgnoreCase("n") || statusInput.equalsIgnoreCase("nej")) {
                updatedIsActive = false;
                validStatusInput = true;
            } else {
                System.out.println("Ugyldigt svar. Skriv j/ja eller n/nej.");
            }
        }
        controller.editMember(selectedMember, updatedName, updatedDateOfBirth, updatedIsActive, updatedIsCompetitive);
        System.out.println("Medlemsinformationer er opdateret.\n" + selectedMember);
    }

    private void deleteMember() {
        System.out.println("Slet medlem valgt. Indtast navn: ");
        String searchText = scanner.nextLine();

        ArrayList<Member> members = controller.searchMembers(searchText);
        if (members.isEmpty()) {
            System.out.println("Medlem ikke fundet.");
            return;
        }
        for (int i = 0; i < members.size(); i++) {
            System.out.println((i + 1) + ". " + members.get(i));
            System.out.println("--------------------------");
        }

        int choice = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Vælg nummer fra navnelisten: ");
                choice = Integer.parseInt(scanner.nextLine());
                if (choice == 0) {
                    System.out.println("Sletning afbrudt.");
                    return;
                }
                if (choice < 1 || choice > members.size()) {
                    System.out.println("Ugyldigt valg. Vælg et nummer fra navnelisten.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt valg. Vælg et nummer fra navnelisten.");
            }
        }
        Member selectedMember = members.get(choice - 1);
        boolean validDeleteInput = false;
        while (!validDeleteInput) {
            System.out.println("Vil du slette " + selectedMember.getName() + " som medlem (j/ja - n/nej)? ");
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("j") || answer.equalsIgnoreCase("ja")) {
                System.out.println(selectedMember.getName() + " er slettet som medlem.");
                controller.deleteMember(selectedMember);
                validDeleteInput = true;
            } else if (answer.equalsIgnoreCase("n") || answer.equals("nej")) {
                System.out.println("Sletning afbrudt.");
                validDeleteInput = true;
            } else {
                System.out.println("Ugyldigt svar. Skriv j/ja eller n/nej.");
            }
        }
    }

    private void showTotalExpectedIncome() {
        int totalIncome = controller.calculateTotalExpectedIncome();
        int totalPaid = controller.calculateTotalPaidQuota();
        int remainingAmount = totalIncome - totalPaid;

        System.out.println("\n=== Forventet samlet kontingentindtægt ===");
        System.out.println("Samlet årlig kontingentindtægt: " + totalIncome + " kr.");

        System.out.println("Allerede betalt: " + totalPaid + " kr.");

        System.out.println("Mangler at blive betalt: " + remainingAmount + " kr.");
    }

    private void showMemberQuota() {
        int memberId = readInt("Indtast medlemsnummer: ");

        Member member = controller.findMemberById(memberId);

        if (member == null) {
            System.out.println("Medlem ikke fundet.");
            return;
        }

        int quota = controller.calculateQuota(memberId);

        System.out.println("Årligt kontingent: " + quota + " kr.");
    }

    private void showMembersInArrears() {

        ArrayList<Member> membersInArrears = controller.getMembersInArrears();

        if (membersInArrears.isEmpty()) {
            System.out.println("Ingen medlemmer er i restance.");
            return;
        }

        for (Member member : membersInArrears) {
            int quota = controller.calculateQuota(member.getMemberId());

            System.out.println("Medlemsnummer: " + member.getMemberId() + "\nNavn: " + member.getName() +
                    "\nSkyldig saldo: " + quota + " kr.\n");
        }

        int totalArrears = controller.calculateTotalArrears();

        System.out.println("--------------------------------");
        System.out.println("Samlet skyldig saldo: " + totalArrears + " kr.");
    }

    private void registerPayment() {
        int memberId = readInt("Indtast medlemsnummer: ");

        Member member = controller.findMemberById(memberId);

        if (member == null) {
            System.out.println("Medlem ikke fundet.");
            return;
        }

        try {
            boolean paymentRegistered = controller.registerPayment(member);

            if (paymentRegistered) {
                System.out.println("\n=== BETALING REGISTRERET ===");
                System.out.println("Medlemsnummer: " + member.getMemberId());
                System.out.println("Navn: " + member.getName());
            } else {
                System.out.println("Betalingen er allerede registreret.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fejl ved gemning af betaling.");
        }
    }

    // ==== COACH-MENU METODER ====

    private void showTrainingTeams(AgeGroup ageGroup) {
        System.out.println("=================");
        System.out.println("= " + ageGroup + " holdet =");
        System.out.println("=================");

        ArrayList<Member> teamMembers = controller.getTrainingTeams(ageGroup);

        if (teamMembers.isEmpty()) {
            System.out.println("Der er ingen medlemmer på dette hold");
            return;
        }

        for (Member member : teamMembers) {
            if (member instanceof CompetitiveSwimmer swimmer) {
                System.out.println("Medlem " + swimmer.getMemberId() + ": " + swimmer.getName());
                System.out.println("Konkurrencesvømmer");
                System.out.println("Discipliner: " + swimmer.getDisciplines());
            } else {
                System.out.println("Medlem " + member.getMemberId() + ": " + member.getName());
                System.out.println("Motionist");
            }
            System.out.println("-----------------------------------");
        }
    }

    private void selectTrainingTeam() {
        AgeGroup ageGroup = selectAgeGroup();

        if (ageGroup != null) {
            showTrainingTeams(ageGroup);
        } else {
            System.out.println("Der er ingen medlemmer på det valgte hold.");
        }
    }

    private void registerTrainingTime() {
        CompetitiveSwimmer swimmer = selectCompetitiveSwimmer();
        if (swimmer == null) {
            return;
        }
        Discipline discipline = selectDiscipline(swimmer);
        if (discipline == null) {
            return;
        }

        LocalDate date = readDate();

        Duration time = readSwimmingTime();

        try {
            boolean isNewBestTime = controller.registerTrainingTime(swimmer, discipline, time, date);

            if (isNewBestTime) {
                System.out.println("\nDen nye træningstid er ny personlig rekord inden for disciplinen!");
            } else {
                System.out.println("\nTræningstiden er registreret, men ikke ny rekord.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fejl: Træningstiden kunne ikke gemmes");
        }
    }

    private void registerCompetitionResult() {
        CompetitiveSwimmer swimmer = selectCompetitiveSwimmer();
        if (swimmer == null) {
            return;
        }
        Discipline discipline = selectDiscipline(swimmer);
        if (discipline == null) {
            return;
        }

        String name = "";

        while (name.isBlank()) {
            System.out.print("Indtast navnet på stævnet: ");
            name = scanner.nextLine().trim();

            if (name.isBlank()) {
                System.out.println("Stævnets navn må ikke være tomt");
            }
        }

        int ranking = 0;

        while (ranking == 0) {
            System.out.print("Indtast svømmerens rangering: ");
            try {
                ranking = Integer.parseInt(scanner.nextLine());

                if (ranking <= 0) {
                    System.out.println("Rangeringen skal være større end 0. Prøv igen.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt input. Indtast et heltal. Prøv igen.\n");
            }
        }

        Duration time = readSwimmingTime();
        LocalDate date = readDate();

        Competition competition = controller.getOrCreateCompetition(name, date);

        try {
            controller.registerCompetitionResult(swimmer, discipline, time, competition, ranking);
            System.out.println("\nResultatet er registreret!");
        } catch (FileNotFoundException e) {
            System.out.println("Fejl: Resultat kunne ikke gemmes.");
        }
    }

    private void showCompetitiveSwimmerResults() {
        CompetitiveSwimmer swimmer = selectCompetitiveSwimmer();

        if (swimmer == null) {
            return;
        }

        ArrayList<TrainingResult> bestResultsDisciplines = controller.findBestResultsForDiscipline(swimmer);
        ArrayList<CompetitionResult> competitionResults = controller.getCompetitionResults(swimmer);

        System.out.println("==== RESULTATOVERSIGT ====");
        System.out.println("Navn: " + swimmer.getName());
        System.out.println("Medlemsnummer: " + swimmer.getMemberId());
        System.out.println();
        System.out.println("==== BEDSTE TRÆNINGSRESULTATER ====");

        if (bestResultsDisciplines.isEmpty()) {
            System.out.println("Der er ingen registrerede træningstider.");
            System.out.println();
        } else {
            for (TrainingResult trainingResult : bestResultsDisciplines) {
                System.out.println("Disciplin: " + trainingResult.getDiscipline());
                System.out.println("Bedste tid: " + formatDuration(trainingResult.getTime()));
                System.out.println("Dato: " + trainingResult.getDate());
                System.out.println();
            }
        }
        System.out.println("==== STÆVNERESULTATER ====");

        if (competitionResults.isEmpty()) {
            System.out.println("Der er ingen registrerede stævneresultater");
            System.out.println();
        } else {
            for (CompetitionResult competitionResult : competitionResults) {
                System.out.println("Stævne: " + competitionResult.getCompetitionName());
                System.out.println("Dato: " + competitionResult.getDate());
                System.out.println("Disciplin: " + competitionResult.getDiscipline());
                System.out.println("Placering: " + competitionResult.getRanking());
                System.out.println("Tid: " + formatDuration(competitionResult.getTime()));
                System.out.println();
            }
        }
    }

    private void showTopFiveInDisciplineForTeam() {
        Discipline discipline = selectDiscipline();
        if (discipline == null) {
            return;
        }

        AgeGroup ageGroup = selectAgeGroup();

        if (ageGroup == null) {
            return;
        }

        ArrayList<TrainingResult> topFive = controller.getTopFiveResults(discipline, ageGroup);

        if (!topFive.isEmpty()) {
            int counter = 1;

            System.out.println("==== TOP 5 RESULTATER I " + discipline.name() + " FOR ALDERSGRUPPEN " + ageGroup.name() + " ====");
            for (TrainingResult result : topFive) {
                String marker = controller.isResultOlderThanThreeMonths(result) ? " (!) " : " "; // Hvis ældre end tre måneder, skriver (!), hvis ikke, skriver " ".

                System.out.println(counter + ". " + result.getSwimmer().getName() + ": " + formatDuration(result.getTime()) + marker + "(opnået den: " + result.getDate() + ")");
                counter++;
            }
        } else {
            System.out.println("Der er ingen resultater for den angivne tid og aldersgruppe!");
        }
    }

// ===== COACH-MENU HJÆLPEMETODER ====

    private CompetitiveSwimmer selectCompetitiveSwimmer() {
        while (true) {
            System.out.println("""
                    \n=== Find konkurrencesvømmer ===
                    1. Søg på navn.
                    2. Søg på medlemsnummer
                    0. Tilbage""");
            int choice = readInt("Valg: ");

            switch (choice) {
                case 1 -> {
                    System.out.print("\nIndtast navn: ");
                    String name = scanner.nextLine();

                    ArrayList<Member> matches = controller.searchMembers(name);

                    // Vi tjekker om listen er tom
                    if (matches.isEmpty()) {
                        System.out.println("Der findes ingen medlemmer med det navn!");

                        // Vi tjekker, om listen indeholder mere end ét match
                    } else if (matches.size() > 1) {
                        System.out.println("Der findes flere medlemmer med det navn:");

                        // Vi udskriver navnene, så brugeren kan vælge
                        int counter = 1;
                        for (Member match : matches) {
                            System.out.println(counter + ". " + match.getName() + " (" + match.getMemberId() + ")");
                            counter++;
                        }

                        int nameChoice;

                        while (true) {
                            nameChoice = readInt("\nVælg det korrekte navn: ");

                            if (nameChoice >= 1 && nameChoice <= matches.size()) {
                                break;
                            }

                            System.out.println("Ugyldigt valg");
                        }

                        // Vi henter det valgte medlem, og tjekker om de er konkurrencesvømmer
                        Member selectedMember = matches.get(nameChoice - 1);

                        CompetitiveSwimmer swimmer = checkCompetitiveSwimmer(selectedMember);
                        if (swimmer != null) {
                            return swimmer;
                        }

                        // Findes der kun ét medlem med det navn, går vi direkte til konkurrencesvømmer-validering
                    } else {
                        Member selectedMember = matches.getFirst();

                        CompetitiveSwimmer swimmer = checkCompetitiveSwimmer(selectedMember);
                        if (swimmer != null) {
                            return swimmer;
                        }
                    }
                }

                case 2 -> {
                    int memberID = readInt("\nIndtast medlemsnummer: ");

                    Member selectedMember = controller.findMemberById(memberID);

                    if (selectedMember == null) {
                        System.out.println("Der findes ingen medlemmer med det medlemsnummer!");
                    } else {
                        CompetitiveSwimmer swimmer = checkCompetitiveSwimmer(selectedMember);
                        if (swimmer != null) {
                            return swimmer;
                        }
                    }
                }

                case 0 -> {
                    return null;
                }

                default -> System.out.println("Ugyldigt input");
            }
        }
    }

    // Hjælpemetode til at tjekke, om Member er en CompetitiveSwimmer
    private CompetitiveSwimmer checkCompetitiveSwimmer(Member member) {
        if (member instanceof CompetitiveSwimmer swimmer) {
            return swimmer;
        } else {
            System.out.println("Medlemmet er ikke konkurrencesvømmer!");
            return null;
        }
    }

    // Vælger disciplin for bestemt svømmer
    private Discipline selectDiscipline(CompetitiveSwimmer swimmer) {
        ArrayList<Discipline> disciplines = swimmer.getDisciplines();

        System.out.println();

        while (true) {
            int counter = 1;

            System.out.println("Vælg disciplin:");

            for (Discipline discipline : disciplines) {
                System.out.println(counter + ". " + discipline);
                counter++;
            }

            System.out.println("0. Tilbage");

            int choice = readInt("Valg: ");

            if (choice == 0) {
                return null;
            }
            if (choice >= 1 && choice <= disciplines.size()) {
                return disciplines.get(choice - 1);
            }
            System.out.println("Ugyldigt valg, prøv igen");
        }
    }

    // Vælger disciplin uafhængigt af svømmer
    private Discipline selectDiscipline() {
        Discipline[] disciplines = Discipline.values();

        while (true) {
            System.out.println("Vælg disciplin:");

            for (int i = 1; i < disciplines.length; i++) {
                System.out.println(i + ". " + disciplines[i]);
            }

            System.out.println("0. Tilbage");
            int choice = readInt("Valg: ");

            if (choice == 0) {
                return null;
            } else if (choice >= 0 && choice <= disciplines.length) {
                return disciplines[choice - 1];
            }

            System.out.println("Ugyldigt valg, prøv igen");
        }
    }

    private Duration readSwimmingTime() {
        int minutes;
        int seconds;
        int hundredths;
        Duration time = null;

        while (time == null) {
            System.out.print("Indtast den nye svømmetid (mm:ss.hh): ");
            String timeInput = scanner.nextLine().trim();

            if (!timeInput.matches("\\d+:\\d{2}\\.\\d{2}")) {
                System.out.println("\nUgyldigt tidsformat. Benyt mm:ss.hh.");
                continue;
            }

            String[] parts = timeInput.split(":");
            String[] timeParts = parts[1].split("\\.");

            try {
                minutes = Integer.parseInt(parts[0]);
                seconds = Integer.parseInt(timeParts[0]);
                hundredths = Integer.parseInt(timeParts[1]);

            } catch (NumberFormatException e) {
                System.out.println("\nDen indtastede tid er ikke gyldig");
                continue;
            }

            if (seconds > 59) {
                System.out.println("\nSekunder skal være mellem 00 og 59");
                continue;
            }

            time = Duration.ofMinutes(minutes).plusSeconds(seconds).plusMillis(hundredths * 10L);
        }
        return time;
    }

    private LocalDate readDate() {
        LocalDate date = null;

        while (date == null) {
            System.out.print("Indtast dato (dd-MM-yyyy): ");
            String dateInput = scanner.nextLine().trim();

            try {
                date = LocalDate.parse(dateInput, formatter);

                if (date.isAfter(LocalDate.now())) {
                    System.out.println("\nDatoen må ikke være i fremtiden");
                    date = null;
                }

            } catch (DateTimeParseException e) {
                System.out.println("\nUgyldig dato, prøv igen. ");
            }
        }
        return date;
    }

    // Formålet med denne metode er, at omdanne Duration til en tekststreng, så svømmetider kan vises i formatet mm:ss.hh fremfor Java's standardformat.
    private String formatDuration(Duration duration) {
        long minutes = duration.toMinutes();
        long seconds = duration.toSecondsPart(); // returnerer den del der er sekunder
        long hundredths = duration.toMillisPart() / 10; // returnerer den del der er millisekunder

        return String.format("%02d:%02d.%02d", minutes, seconds, hundredths);
    }

    private AgeGroup selectAgeGroup() {
        while (true) {
            System.out.println("""
                    \n=== Vælg hold ===
                    1. Junior
                    2. Senior
                    0. Tilbage""");

            int choice = readInt("Valg: ");

            switch (choice) {
                case 1 -> {
                    return AgeGroup.JUNIOR;
                }
                case 2 -> {
                    return AgeGroup.SENIOR;
                }
                case 0 -> {
                    return null;
                }
                default -> System.out.println("Ugyldigt valg");
            }
        }
    }
}



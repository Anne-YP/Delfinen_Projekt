package datasource;

import domain_model.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;


public class FileHandler {
    private final String fileName;
    private int skippedLineCount;
    private static final String MEMBER_HEADER = "name;dateOfBirth;memberId;isActive;isCompetitive;quotaPaid;disciplines";
    private static final String TRAINING_HEADER = "memberID;discipline;time;date";
    private static final String COMPETITION_HEADER = "competitionName;competitionDate;memberID;discipline;ranking;time";

    public FileHandler(String fileName) {
        this.fileName = fileName;
        this.skippedLineCount = 0;
    }


    // 1) === Metode til at skrive TIL CSV filen ===
    // public void saveMembers(Arraylist<Member> members) + exception
    // PrintStream
    // Husk at skrive HEADER til fil
    // enhanced for-loop, hvor objekterne skrives til CSV-linje
    // Husk at lukke PrintStream

    public void saveMembers(ArrayList<Member> members) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(fileName)) {
            output.println(MEMBER_HEADER);

            for (Member member : members) {
                output.println(memberToCsvLine(member));
            }

        }
    }


    // 2) === Metode til at omskrive objekt til CSV linje ===
    // private String toCSVLine(Member member)
    // String name = member.getName(); ... getters ...
    // return String.join(";", name....)

    private String memberToCsvLine(Member member) {
        String name = member.getName();
        String dateOfBirth = String.valueOf(member.getDateOfBirth());
        String memberId = String.valueOf(member.getMemberId());
        String isActive = String.valueOf(member.isActive());
        String isCompetitive = String.valueOf(member.isCompetitive());
        String quotaPaid = String.valueOf(member.isQuotaPaid());
        String disciplines = ""; // Starter tom, da ikke alle har discipliner.

        // Vi undersøger om medlemmet er konkurrencesvømmer
        if (member instanceof CompetitiveSwimmer swimmer) {
            ArrayList<Discipline> swimmerDisciplines = swimmer.getDisciplines(); // Vi henter svømmerens discipliner

            for (Discipline discipline : swimmerDisciplines) { // Vi gennemgår disciplinerne én ad gangen
                disciplines += discipline.name() + ","; // Vi henter enum-navnene og tilføjer komma imellem
            }

            if (!disciplines.isEmpty()) {
                disciplines = disciplines.substring(0, disciplines.length() - 1); // Vi fjerner det sidste overflødige komma
            }
        }

        return String.join(";", name, dateOfBirth, memberId, isActive, isCompetitive, quotaPaid, disciplines);
    }


    // 3) === Metode til at læse FRA CSV filen ===
    // public ArrayList<Member> loadMembers() + exception
    // ArrayList<Member> members = new ArrayList<>();
    // Scanner(new File(fileName));
    // skippedLineCount = 0;
    /* Hvis filen ikke er tom, skip første linje som er header

    if (scanner.hasNextLine()) {
            scanner.nextLine();
        } else {
            return movies;
        }

     */

    // while-loop som kører CSV-linjerne igennem og gemmer dem i String line (som bruges i parseMember)
    // Derefter omdannes string til Member-objekt gennem parseMember()

    public ArrayList<Member> loadMembers() throws FileNotFoundException {
        ArrayList<Member> members = new ArrayList<>();

        skippedLineCount = 0;

        try (Scanner scanner = new Scanner(new File(fileName))) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                return members;
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Member member = parseMember(line);

                if (member != null) {
                    members.add(member);
                } else {
                    skippedLineCount++;
                }
            }
        }
        return members;
    }


    // 4) === Metode til at konvertere en CSV-linje til et Member-objekt ===
    // static Member parseMember(String line)
    // Opret et String-array (fx String[] fields = ...) som splitter CSV-filen i fx alder, fødselsdato osv. (line.split(";", -1));
    /*

    if (fields.length != [antal af attributter]) {
            return null;
        }

     */

    // try/catch: String name = fields[0]; osv.) + DateTimeParseException || IllegalArgumentException (return null)
    // return new Member(name, osv...)

    static Member parseMember(String line) {
        String[] fields = line.split(";", -1);

        if (fields.length != 7) {
            return null;
        }

        try {
            String name = fields[0];
            LocalDate dateOfBirth = LocalDate.parse(fields[1]);
            int memberId = Integer.parseInt(fields[2]);
            boolean isActive = Boolean.parseBoolean(fields[3]);
            boolean isCompetitive = Boolean.parseBoolean(fields[4]);
            boolean quotaPaid = Boolean.parseBoolean(fields[5]);
            ArrayList<Discipline> disciplines = new ArrayList<>();

            if (!fields[6].isEmpty()) {
                String[] disciplineFields = fields[6].split(",");

                for (String discipline : disciplineFields) {
                    disciplines.add(Discipline.valueOf(discipline)); // Vi omdanner teksten til den tilsvarende enum-værdi og tilføjer den til listen
                }
            }

            if (isCompetitive) {
                return new CompetitiveSwimmer(name, dateOfBirth, memberId, isActive, isCompetitive, disciplines, 0);
            } else {
                return new Member(name, dateOfBirth, memberId, isActive, isCompetitive, quotaPaid);
            }
        } catch (DateTimeException | IllegalArgumentException e) {
            return null;
        }
    }


    // 5) === Metode til at udskrive skippedLineCount (getter) ===
    // public int getSkippedLineCount() { return skippedLineCount }

    public int getSkippedLineCount() {
        return skippedLineCount;
    }

    public void saveTrainingResults(ArrayList<TrainingResult> trainingResults) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(fileName)) {

            output.println(TRAINING_HEADER);

            for (TrainingResult result : trainingResults) {
                output.println(trainingToCSVLine(result));
            }
        }
    }

    public String trainingToCSVLine(TrainingResult result) {
       /*
       Jeg vælger kun at gemme memberID og ikke navn osv.,
       da de oplysninger allerede er gemt i members.csv og vi
       gerne vil undgå at have samme oplysninger flere steder.
        */

        String memberID = String.valueOf(result.getSwimmer().getMemberId());
        String discipline = result.getDiscipline().name();
        String time = String.valueOf(result.getTime().toMillis());
        String date = result.getDate().toString();

        return String.join(";", memberID, discipline, time, date);
    }

    /*
    Metoden herunder skal have ArrayList<Member> som parameter,
    da TrainingResult-konstruktøren forventer et CompetitiveSwimmer-objekt,
    men når vi læser fra CSV-filen får vi kun medlemsnummeret og skal
    derfor slå selve medlemmet op i medlemslisten.
     */

    public ArrayList<TrainingResult> loadTrainingResults(ArrayList<Member> members) throws FileNotFoundException {
        ArrayList<TrainingResult> trainingResults = new ArrayList<>();

        skippedLineCount = 0;

        try (Scanner scanner = new Scanner(new File(fileName))) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                return trainingResults;
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                TrainingResult result = parseTrainingResult(line, members);

                if (result != null) {
                    trainingResults.add(result);
                } else {
                    skippedLineCount++;
                }
            }
        }
        return trainingResults;
    }

    public TrainingResult parseTrainingResult(String line, ArrayList<Member> members) {
        String[] fields = line.split(";", -1);

        if (fields.length != 4) {
            return null;
        }

        try {
            int memberID = Integer.parseInt(fields[0]);
            Discipline discipline = Discipline.valueOf(fields[1]);
            Duration time = Duration.ofMillis(Long.parseLong(fields[2]));
            LocalDate date = LocalDate.parse(fields[3]);


            for (Member member : members) {
                if (member.getMemberId() == memberID) {
                    if (member instanceof CompetitiveSwimmer swimmer) {
                        return new TrainingResult(swimmer, discipline, time, date);
                    }
                }
            }
            return null;

        } catch (DateTimeException | IllegalArgumentException e) {
            return null;
        }
    }

    public ArrayList<CompetitionResult> loadCompetitionResults(ArrayList<Member> members, ArrayList<Competition> competitions) throws FileNotFoundException {
        ArrayList<CompetitionResult> competitionResults = new ArrayList<>();

        skippedLineCount = 0;

        try (Scanner scanner = new Scanner(new File(fileName))) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                return competitionResults;
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                CompetitionResult result = parseCompetitionResult(line, members, competitions);

                if (result != null) {
                    competitionResults.add(result);
                } else {
                    skippedLineCount++;
                }
            }
        }
        return competitionResults;
    }

    public String competitionToCSVLine(CompetitionResult result) {
        String competitionName = result.getCompetitionName();
        String competitionDate = result.getDate().toString();
        String memberID = String.valueOf(result.getSwimmer().getMemberId());
        String discipline = result.getDiscipline().name();
        String ranking = String.valueOf(result.getRanking());
        String time = String.valueOf(result.getTime().toMillis());

        return String.join(";", competitionName, competitionDate, memberID, discipline, ranking, time);
    }

    public void saveCompetitionResults(ArrayList<CompetitionResult> results) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(fileName)) {

            output.println(COMPETITION_HEADER);

            for (CompetitionResult result : results) {
                output.println(competitionToCSVLine(result));
            }
        }
    }

    public CompetitionResult parseCompetitionResult(String line, ArrayList<Member> members, ArrayList<Competition> competitions) {
        String[] fields = line.split(";", -1);

        if (fields.length != 6) {
            return null;
        }

        try {
            String competitionName = fields[0];
            LocalDate competitionDate = LocalDate.parse(fields[1]);
            int memberID = Integer.parseInt(fields[2]);
            Discipline discipline = Discipline.valueOf((fields[3]));
            int ranking = Integer.parseInt(fields[4]);
            Duration time = Duration.ofMillis(Long.parseLong(fields[5]));

            // Vi sikrer at medlemmet både findes og er konkurrencesvømmer:
            CompetitiveSwimmer swimmer = null;

            for (Member member : members) {
                if (member.getMemberId() == memberID && member instanceof CompetitiveSwimmer) {
                    swimmer = (CompetitiveSwimmer) member;
                    break;
                }
            }
            if (swimmer == null) {
                return null;
            }

            // Vi gennemløber listen af stævner og leder efter et stævne med samme navn og dato.
            // Dette er vigtigt, da flere medlemmer kan have deltaget i samme stævne, og de alle skal referere til samme Competition-objekt.
            Competition competition = null;

            for (Competition exsitstingCompetition : competitions) {
                if (exsitstingCompetition.getCompetitionName().equalsIgnoreCase(competitionName)) {
                    competition = exsitstingCompetition;
                    break;
                }
            }

            if (competition == null) {
                competition = new Competition(competitionName, competitionDate);
                competitions.add(competition);
            }

            return new CompetitionResult(swimmer, discipline, time, competition, ranking);
        } catch (DateTimeException |
                 IllegalArgumentException e) {
            return null;
        }
    }
}

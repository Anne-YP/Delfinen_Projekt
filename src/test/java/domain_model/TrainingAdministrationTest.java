package domain_model;

import datasource.FileHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TrainingAdministrationTest {
    private FileHandler fileHandler;
    private MemberAdministration memberAdministration;
    private TrainingAdministration trainingAdministration;

    @BeforeEach
    void setup() {
        fileHandler = new FileHandler("text.txt");
        memberAdministration = new MemberAdministration(fileHandler);
        trainingAdministration = new TrainingAdministration(memberAdministration, fileHandler);
    }

    @Test
    void getTrainingTeamsJunior() throws FileNotFoundException {
        // Arrange
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(15), true, false, new ArrayList<>());
        memberAdministration.addMember("Peter", LocalDate.now().minusYears(25), true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = trainingAdministration.getTrainingTeams(AgeGroup.JUNIOR);
        // Assert
        assertEquals(1, result.size());
        assertEquals("Mille", result.get(0).getName());
    }

    @Test
    void getTrainingTeamsSenior() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(15), true, false, new ArrayList<>());
        memberAdministration.addMember("Peter", LocalDate.now().minusYears(25), true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = trainingAdministration.getTrainingTeams(AgeGroup.SENIOR);
        // Assert
        assertEquals(1, result.size());
        assertEquals("Peter", result.get(0).getName());
    }

    @Test
    void findBestTrainingResultNoResults() {
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                1000, true, true, disciplines, 0);
        // Act
        TrainingResult result = trainingAdministration.findBestTrainingResult(swimmer, Discipline.CRAWL);
        // Assert
        assertNull(result);
    }

    @Test
    void findBestTrainingResultReturnsFastestTime() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                        1000, true, true, disciplines, 0);

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(10), LocalDate.now());

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(5), LocalDate.now());

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(8), LocalDate.now());
        // Act
        TrainingResult result = trainingAdministration.findBestTrainingResult(swimmer, Discipline.CRAWL);
        // Assert
        assertNotNull(result);
        assertEquals(Duration.ofMinutes(1).plusSeconds(5), result.getTime());
    }

    @Test
    void findBestResultsForDiscipline() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BUTTERFLY);

        CompetitiveSwimmer swimmer =
                new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20), 1000,
                        true, true, disciplines, 0);

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(10), LocalDate.now());

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(5), LocalDate.now());

        trainingAdministration.registerTrainingTime(swimmer, Discipline.BUTTERFLY,
                Duration.ofMinutes(1).plusSeconds(20), LocalDate.now());

        trainingAdministration.registerTrainingTime(swimmer, Discipline.BUTTERFLY,
                Duration.ofMinutes(1).plusSeconds(15), LocalDate.now());
        // Act
        ArrayList<TrainingResult> results = trainingAdministration.findBestResultsForDiscipline(swimmer);
        TrainingResult result = trainingAdministration.findBestTrainingResult(swimmer, Discipline.CRAWL);
        // Assert
        assertNotNull(result);
        assertEquals(Duration.ofMinutes(1).plusSeconds(5), result.getTime());
        assertEquals(Discipline.CRAWL, result.getDiscipline());
        assertEquals(2, results.size());
    }

    @Test
    void registerTrainingTimeFirstResultReturnsTrue() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                        1000, true, true, disciplines, 0);
        // Act
        boolean result = trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(10), LocalDate.now());
        // Assert
        assertTrue(result);
    }

    @Test
    void registerTrainingTimeNewBestTimeReturnsTrue() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                1000, true, true, disciplines, 0);

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(10), LocalDate.now());
        // Act
        boolean result =
                trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                        Duration.ofMinutes(1).plusSeconds(5), LocalDate.now());
        // Assert
        assertTrue(result);
    }

    @Test
    void testRegisterTrainingTimeSlowerTimeReturnsFalse() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                1000, true, true, disciplines, 0);

        trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(10), LocalDate.now());
        // Act
        boolean result =
                trainingAdministration.registerTrainingTime(swimmer, Discipline.CRAWL,
                        Duration.ofMinutes(1).plusSeconds(20), LocalDate.now());
        // Assert
        assertFalse(result);
    }
}
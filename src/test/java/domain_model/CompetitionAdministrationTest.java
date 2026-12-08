package domain_model;

import datasource.FileHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionAdministrationTest {
    private FileHandler fileHandler;
    private MemberAdministration memberAdministration;
    private CompetitionAdministration competitionAdministration;

    @BeforeEach
    void setUp() {

        fileHandler = new FileHandler("test.txt");

        memberAdministration =
                new MemberAdministration(fileHandler);

        competitionAdministration =
                new CompetitionAdministration(
                        memberAdministration,
                        fileHandler);
    }

    @Test
    void testGetOrCreateCompetitionCreatesNewCompetition() {
        // Arrange
        String competitionName = "DM";
        LocalDate competitionDate = LocalDate.of(2026, 6, 15);
        // Act
        Competition competition = competitionAdministration.getOrCreateCompetition(competitionName, competitionDate);
        // Assert
        assertNotNull(competition);
        assertEquals("DM", competition.getCompetitionName());
        assertEquals(1, competitionAdministration.getCompetitions().size());
    }

    @Test
    void testGetOrCreateCompetitionReturnsExistingCompetition() {
        // Arrange
        String competitionName = "DM";
        LocalDate competitionDate = LocalDate.of(2026, 6, 15);
        // Act
        Competition competition1 = competitionAdministration.getOrCreateCompetition(competitionName, competitionDate);
        Competition competition2 = competitionAdministration.getOrCreateCompetition(competitionName, competitionDate);
        // Assert
        assertEquals(1, competitionAdministration.getCompetitions().size());
        assertSame(competition1, competition2);
    }

    @Test
    void testGetOrCreateCompetitionMultipleCompetitionsWithSameNameButDifferentDatesCreatesMSeperateCompetitions() {
        // Arrange
        String competitionName1 = "DM";
        LocalDate competitionDate1 = LocalDate.of(2026, 6, 15);

        String competitionName2 = "DM";
        LocalDate competitionDate2 = LocalDate.of(2025, 6, 15);
        // Act
        Competition competition1 = competitionAdministration.getOrCreateCompetition(competitionName1, competitionDate1);
        Competition competition2 = competitionAdministration.getOrCreateCompetition(competitionName2, competitionDate2);
        // Assert
        assertEquals(2, competitionAdministration.getCompetitions().size());
    }

    @Test
    void testGetCompetitionResultsReturnsOnlyResultsForSelectedSwimmer() throws FileNotFoundException {
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer1 = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                        1000, true, true, disciplines, 0);
        CompetitiveSwimmer swimmer2 = new CompetitiveSwimmer("Emma", LocalDate.now().minusYears(18),
                        1001, true, true, disciplines, 0);

        Competition competition = competitionAdministration.getOrCreateCompetition("DM",
                        LocalDate.of(2026, 6, 15));
        competitionAdministration.registerCompetitionResult(swimmer1, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(5), competition, 1);
        competitionAdministration.registerCompetitionResult(swimmer2, Discipline.CRAWL,
                Duration.ofMinutes(1).plusSeconds(12), competition, 2);

        // Act
        ArrayList<CompetitionResult> results = competitionAdministration.getCompetitionResults(swimmer1);
        // Assert
        assertEquals(1, results.size());
        assertEquals(swimmer1, results.get(0).getSwimmer());
    }

    @Test
    void testGetCompetitionResultsReturnsEmptyListWhenNoResultsExist() {
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        CompetitiveSwimmer swimmer = new CompetitiveSwimmer("Mille", LocalDate.now().minusYears(20),
                1000, true, true, disciplines, 0);
        // Act
        ArrayList<CompetitionResult> results = competitionAdministration.getCompetitionResults(swimmer);
        // Assert
        assertTrue(results.isEmpty());
    }
}
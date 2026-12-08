package controller;

import datasource.FileHandler;
import domain_model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControllerTest {
    private Controller controller;
    private MemberAdministration memberAdministration;
    private QuotaAdministration quotaAdministration;
    private TrainingAdministration trainingAdministration;
    private CompetitionAdministration competitionAdministration;
    private FileHandler fileHandler;

    @BeforeEach
    void setUp() {
        fileHandler = new FileHandler("test.txt");
        memberAdministration = new MemberAdministration(fileHandler);
        quotaAdministration = new QuotaAdministration(fileHandler);
        trainingAdministration = new TrainingAdministration(memberAdministration, fileHandler);
        competitionAdministration = new CompetitionAdministration(memberAdministration, fileHandler);

        controller = new Controller(memberAdministration, quotaAdministration, trainingAdministration, competitionAdministration);
}

    @Test
    void testSelectUserRoleChairman() {
        // Arrange
        // Act
        UserRole role = controller.selectUserRole(1);
        // Assert
        assertEquals(UserRole.CHAIRMAN, role);
    }

    @Test
    void testSelectUserRoleTreasurer() {
        // Arrange
        // Act
        UserRole role = controller.selectUserRole(2);
        // Assert
        assertEquals(UserRole.TREASURER, role);
    }

    @Test
    void testSelectUserRoleCoach() {
        // Arrange
        // Act
        UserRole role = controller.selectUserRole(3);
        // Assert
        assertEquals(UserRole.COACH, role);
    }

    @Test
    void testSelectUserRoleInvalidChoiceThrowsException() {
        // Act
        // Assert
        assertThrows(IllegalArgumentException.class, () -> controller.selectUserRole(8));
    }
}
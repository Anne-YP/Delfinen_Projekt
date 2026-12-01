package domain_model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MemberTest {

    @Test
    void testSetNameValid() {
        // Arrange
        Member member = new Member("Niels", LocalDate.now().minusYears(20),
                1000, true, false);
        // Act
        member.setName("Peter");
        // Assert
        assertEquals("Peter", member.getName());
    }

    @Test
    void testSetNameBlankThrowsException() {
        // Arrange
        Member member = new Member("Jacob", LocalDate.now().minusYears(25),
                1000, true, false);
        // Act
        // Assert
        assertThrows(IllegalArgumentException.class, () -> member.setName(""));
    }

    @Test
    void testSetNameNullThrowsException () {
        // Arrange
        Member member = new Member("Mina", LocalDate.now().minusYears(19),
                1000, true, false);
        // Act
        // Assert
        assertThrows(IllegalArgumentException.class, () -> member.setName(null));
    }

    @Test
    void setDateOfBirth() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        member.setDateOfBirth(LocalDate.now().minusYears(20));
        // Assert
        assertEquals(LocalDate.now().minusYears(20), member.getDateOfBirth());
    }

    @Test
    void setDateOfBirthFutureThrowsException() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        // Assert
        assertThrows(IllegalArgumentException.class, ()
                -> member.setDateOfBirth(LocalDate.now().plusYears(1)));
    }

    @Test
    void setDateOfBirthTooOldThrowsException() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        // Assert
        assertThrows(IllegalArgumentException.class, ()
                -> member.setDateOfBirth(LocalDate.now().minusYears(120)));
    }

    @Test
    void setDateOfBirthUpdatesAgeGroupToSenior() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        member.setDateOfBirth(LocalDate.now().minusYears(25));
        // Assert
        assertEquals(AgeGroup.SENIOR, member.getAgeGroup());
    }

    @Test
    void setDateOfBirthUpdatesAgeGroupToJunior() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(25),
                1000, true, false);
        // Act
        member.setDateOfBirth(LocalDate.now().minusYears(16));
        // Assert
        assertEquals(AgeGroup.JUNIOR, member.getAgeGroup());
    }

    @Test
    void testGetAge() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        int age = member.getAge();
        // Assert
        assertEquals(17, age);
    }

    @Test
    void testCalculateAgeGroupJunior() {
        // Hvis medlemmets alder er under 18 år, skal ageGroup være JUNIOR
        // Arrange - opret et medlem på 17 år
        Member member = new Member("Signe", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act - Hent ageGroup (Sker i konstruktøren)
        // Assert - ageGroup skal være JUNIOR
        assertEquals(AgeGroup.JUNIOR, member.getAgeGroup());
    }

    @Test
    void testCalculateAgeGroupSenior() {
        // Hvis medlemmet er præcist 18 år, skla ageGroup være SENIOR
        // Arrange
        // Act
        Member member = new Member("Lasse", LocalDate.now().minusYears(18),
                1001, true, false);
        // Assert
        assertEquals(AgeGroup.SENIOR, member.getAgeGroup());
    }
}
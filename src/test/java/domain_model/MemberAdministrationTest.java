package domain_model;

import datasource.FileHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


class MemberAdministrationTest {
    private FileHandler fileHandler;
    private MemberAdministration memberAdministration;

    @BeforeEach
    void setUp() {
        fileHandler = new FileHandler("test.txt");
        memberAdministration = new MemberAdministration(fileHandler);
    }

    @Test
    void testAddRegularMember() throws FileNotFoundException {
        // Arrange
        // Act
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Assert
        assertEquals(1, memberAdministration.getMembers().size());
        Member member = memberAdministration.getMembers().get(0);

        assertEquals("Mille", member.getName());
        assertFalse(member.isCompetitive());
    }

    @Test
    void testAddCompetitiveSwimmer() throws FileNotFoundException{
        // Arrange
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BUTTERFLY);
        // Act
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(20),
                true, true, disciplines);
        // Assert
        assertEquals(1, memberAdministration.getMembers().size());
        Member member = memberAdministration.getMembers().get(0);

        assertTrue(member instanceof CompetitiveSwimmer);
    }

    @Test
    void testMemberIdIncrement() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        memberAdministration.addMember("Peter", LocalDate.now().minusYears(28),
                true, false, new ArrayList<>());

        // Act
        ArrayList<Member> members = memberAdministration.getMembers();

        // Assert
        assertEquals(1000, members.get(0).getMemberId());
        assertEquals(1001, members.get(1).getMemberId());
        assertEquals(2, members.size());
    }

    @Test
    void testSearchExistingMember() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = memberAdministration.searchMembers("Mille");
        // Assert
        assertEquals(1, result.size());
        assertEquals("Mille", result.get(0).getName());
    }

    @Test
    void testSearchPartialName() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = memberAdministration.searchMembers("Mil");
        // Assert
        assertEquals(1, result.size());
        assertEquals("Mille Hansen", result.get(0).getName());
    }

    @Test
    void testSearchCaseInsensitive() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = memberAdministration.searchMembers("mille");
        // Assert
        assertEquals(1, result.size());
        assertEquals("Mille Hansen", result.get(0).getName());
    }

    @Test
    void testSearchNoMatch() throws FileNotFoundException {
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        ArrayList<Member> result = memberAdministration.searchMembers("Peter");
        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void testDeleteExistingMember() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());

        Member member = memberAdministration.getMembers().get(0);
        // Act
        boolean result = memberAdministration.deleteMember(member);
        // Assert
        assertTrue(result);
        assertEquals(0, memberAdministration.getMembers().size());
    }

    @Test
    void testDeleteNonExistingMember() {
        // Arrange
        Member member = new Member("Mille Hansen", LocalDate.now().minusYears(20),
                1000, false, false);
        // Act
        boolean result = memberAdministration.deleteMember(member);
        // Assert
        assertFalse(result);
        assertTrue(memberAdministration.getMembers().isEmpty());
    }

    @Test
    void testEditExistingMember() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        Member member = memberAdministration.getMembers().get(0);
        // Act
        boolean result = memberAdministration.editMember(
                member,
                "Emma",
                LocalDate.now().minusYears(25),
                false,
                true);
        // Assert
        assertTrue(result);
        assertEquals("Emma", member.getName());
        assertEquals(LocalDate.now().minusYears(25), member.getDateOfBirth());
        assertFalse(member.isActive());
        assertTrue(member.isCompetitive());
    }

    @Test
    void testNonExistingMember() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(17),
                1000, true, false);
        // Act
        boolean result = memberAdministration.editMember(member, "Emma",
                LocalDate.now().minusYears(25), false, true);
        // Assert
        assertFalse(result);
        assertEquals("Mille", member.getName());
        assertTrue(member.isActive());
        assertFalse(member.isCompetitive());
    }

    @Test
    void tesRegisterPaymentFirstTime() throws FileNotFoundException{
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(20),
                1000, true, false);
        // Act
        boolean result = memberAdministration.registerPayment(member);
        // Assert
        assertTrue(result);
        assertTrue(member.isQuotaPaid());
    }

    @Test
    void testRegisterPaymentAlreadyPaid() throws FileNotFoundException{
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(20),
                1000, true, false);
        member.setQuotaPaid(true);
        // Act
        boolean result = memberAdministration.registerPayment(member);
        // Assert
        assertFalse(result);
        assertTrue(member.isQuotaPaid());
    }

    @Test
    void testFindExistingMemberById() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        Member result = memberAdministration.findMemberById(1000);
        // Assert
        assertNotNull(result);
        assertEquals("Mille Hansen", result.getName());
        assertEquals(1000, result.getMemberId());
    }

    @Test
    void testFindNonExistingMemberById() throws FileNotFoundException{
        // Arrange
        memberAdministration.addMember("Mille Hansen", LocalDate.now().minusYears(20),
                true, false, new ArrayList<>());
        // Act
        Member result = memberAdministration.findMemberById(9999);
        // Assert
        assertNull(result);
    }
}


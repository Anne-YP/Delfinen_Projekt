package domain_model;

import datasource.FileHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class QuotaAdministrationTest {
    private QuotaAdministration quotaAdministration;

    @BeforeEach
    void setUp() {
        FileHandler fileHandler = new FileHandler("test.txt");
        quotaAdministration = new QuotaAdministration(fileHandler);
    }

    @Test
    void calculateQuotaPassiveMember() {
        // Arrange
        Member member = new Member("Mille", LocalDate.now().minusYears(20), 1000, false, false);
        // Act
        int quota = quotaAdministration.calculateQuota(member);
        // Assert
        assertEquals(Quota.PASSIVE_MEMBER, quota);
        assertEquals(500, quota);
    }

    @Test
    void calculateQuotaActiveJuniorMember() {
        // Arrange
        Member member = new Member("Peter", LocalDate.now().minusYears(16), 1001, true, false);
        // Act
        int quota = quotaAdministration.calculateQuota(member);
        // Assert
        assertEquals(Quota.JUNIOR_MEMBER, quota);
        assertEquals(1000, quota);
    }

    @Test
    void calculateQuotaActiveSeniorMember() {
        // Arrange
        Member member = new Member("Line", LocalDate.now().minusYears(26), 1002, true, false);
        // Act
        int quota = quotaAdministration.calculateQuota(member);
        // Assert
        assertEquals(Quota.SENIOR_MEMBER, quota);
        assertEquals(1600, quota);
    }

    @Test
    void calculateQuotaActiveSeniorDiscount() {
        // Arrange
        Member member = new Member("Hans", LocalDate.now().minusYears(70), 1003, true, false);
        // Act
        int quota = quotaAdministration.calculateQuota(member);
        // Assert
        assertEquals(1200, quota);
        assertEquals(Quota.SENIOR_MEMBER * Quota.SENIOR_DISCOUNT_PERCENT / 100, quota);
    }

    @Test
    void calculateTotalExpectedIncome() {
        // Arrange
        ArrayList<Member> members = new ArrayList<>();
        members.add(new Member("Mikkel", LocalDate.now().minusYears(20), 1000, false, false));
        members.add(new Member("Lærke", LocalDate.now().minusYears(15), 1001, true, false));
        members.add(new Member("Pia", LocalDate.now().minusYears(45), 1002, true, false));
        // Act
        int totalIncome = quotaAdministration.calculateTotalExpectedIncome(members);
        // Assert
        assertEquals(3100, totalIncome);
    }

    @Test
    void testGetMembersInArrearsReturnsUnpaidMembers() {
        // Arrange
        ArrayList<Member> members = new ArrayList<>();
        Member unpaidMember = new Member("Mikkel", LocalDate.now().minusYears(20), 1000, true, false, false);
        Member member1 = new Member("Mille", LocalDate.now().minusYears(20), 1001, true, false, true);
        Member member2 = new Member("Emma", LocalDate.now().minusYears(15), 1002, true, false, true);
        members.add(unpaidMember);
        members.add(member1);
        members.add(member2);
        // Act
        ArrayList<Member> result = quotaAdministration.getMembersInArrears(members);
        // Assert
        assertEquals(1, result.size());
        assertTrue(result.contains(unpaidMember));
    }

    @Test
    void testGetMembersInArrearsExcludesPaidMembers() {
        // Arrange
        ArrayList<Member> members = new ArrayList<>();
        Member member = new Member("Mille", LocalDate.now().minusYears(20), 1001, true, false, true);
        members.add(member);
        // Act
        ArrayList<Member> result = quotaAdministration.getMembersInArrears(members);
        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetMembersInArrearGetOnlyUnpaidMembers() {
        // Arrange
        ArrayList<Member> members = new ArrayList<>();
        Member unpaidMember = new Member("Mikkel", LocalDate.now().minusYears(20), 1000, true, false, false);
        Member paidMember = new Member("Mille", LocalDate.now().minusYears(20), 1001, true, false, true);
        Member unpaidMember2 = new Member("Emma", LocalDate.now().minusYears(15), 1002, true, false, false);
        members.add(unpaidMember);
        members.add(paidMember);
        members.add(unpaidMember2);
        // Act
        ArrayList<Member> result = quotaAdministration.getMembersInArrears(members);
        // Assert
        assertEquals(2, result.size());

        assertTrue(result.contains(unpaidMember));
        assertTrue(result.contains(unpaidMember2));

        assertFalse(result.contains(paidMember));
    }
}
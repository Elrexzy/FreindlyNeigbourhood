import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BillTest {

    @Test
    void testThatICanRetrieveTheTotalBill() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        assertEquals(12000, bill.getAmount());
    }

    @Test
    void testThatICanCalculateEachNeighboursContribution() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        assertEquals(3000, bill.calculateContribution(4));
    }

    @Test
    void testThatICannotCalculateContributionWithZeroNeighbours() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        assertThrows(IllegalArgumentException.class, () -> bill.calculateContribution(0));
    }

    @Test
    void testThatICanRetrieveABillId() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        assertEquals(1, bill.getBillId());
    }

    @Test
    void testThatICanRetrieveTheBillDueDate() {
        LocalDate dueDate = LocalDate.of(2026, 12, 30);
        Bill bill = new Bill(1, 12000, dueDate, "PENDING");
        assertEquals(dueDate, bill.getDueDate());
    }

    @Test
    void testThatICanMarkABillAsPaid() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        bill.markAsPaid();
        assertEquals("PAID", bill.getStatus());
    }

    @Test
    void testThatICanCheckIfABillIsPaid() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PAID");
        assertTrue(bill.isPaid());
    }

    @Test
    void testThatICanCheckIfABillIsPending() {
        Bill bill = new Bill(1, 12000, LocalDate.of(2026, 12, 30), "PENDING");
        assertFalse(bill.isPaid());
    }

    @Test
    void testThatICannotCreateABillWithNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Bill(1, -5000, LocalDate.of(2026, 12, 30), "PENDING"));
    }
}
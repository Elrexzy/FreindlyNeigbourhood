import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class BillTest {

    @Test
    void testThatICanCalculateTheTotalBill() {
        Bill bill = new Bill(1, 12000, "PENDING");
        assertEquals(12000, bill.calculateBill());
    }

    @Test
    void testThatICanCalculateEachNeighboursContribution() {
        Bill bill = new Bill(1, 12000, "PENDING");
        assertEquals(3000, bill.calculateContribution(4));
    }

    @Test
    void testThatICannotCalculateContributionWithZeroNeighbours() {
        Bill bill = new Bill(1, 12000, "PENDING");
        assertThrows(IllegalArgumentException.class, () -> bill.calculateContribution(0));
    }

    @Test
    void testThatICanRetrieveABillId() {
        Bill bill = new Bill(1, 12000, "PENDING");
        assertEquals(1, bill.getBillId());
    }

    @Test
    void testThatICanMarkABillAsPaid() {
        Bill bill = new Bill(1, 12000, "PENDING");
        bill.markAsPaid();
        assertEquals("PAID", bill.getStatus());
    }

    @Test
    void testThatICanCheckIfABillIsPaid() {
        Bill bill = new Bill(1, 12000, "PAID");
        assertTrue(bill.isPaid());
    }

    @Test
    void testThatICanCheckIfABillIsPending() {
        Bill bill = new Bill(1, 12000, "PENDING");
        assertFalse(bill.isPaid());
    }

    @Test
    void testThatICannotCreateABillWithNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Bill(1, -5000, "PENDING"));
    }
}
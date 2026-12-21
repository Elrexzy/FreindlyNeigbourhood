public class Bill {

    private final int billId;
    private final double amount;
    private String status;

    public Bill(int billId, double amount, String status) {
        if (amount < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative");
        }

        this.billId = billId;
        this.amount = amount;
        this.status = status;
    }
    public int getBillId(){
        return billId;
    }

    public double calculateBill() {
        return amount;
    }

    public double calculateContribution(int numberOfNeighbours) {
        if (numberOfNeighbours <= 0) {
            throw new IllegalArgumentException("Number of neighbours must be greater than zero");
        }
        return amount / numberOfNeighbours;
    }

    public void markAsPaid() {
        status = "PAID";
    }

    public boolean isPaid() {
        return status.equals("PAID");
    }

    public String getStatus() {
        return status;
    }
}
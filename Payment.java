import java.time.LocalDate;     // --- used for validity period of payment
public class Payment {
    private String paymentId;
    private String residentId;
    private double amount;
    private LocalDate datePaid;
    private LocalDate validUntil;

    public Payment(String paymentId, String residentId, double amount, LocalDate datePaid, LocalDate validUntil) {
        this.paymentId = paymentId;
        this.residentId = residentId;
        this.amount = amount;
        this.datePaid = datePaid;
        this.validUntil = validUntil;
    }
    public boolean isValid() {
        return !LocalDate.now().isAfter(validUntil);
    }
}

import java.math.BigDecimal;

public class Doctor {
    private final String doctorId;
    private BigDecimal consultationFee;

    public Doctor(String doctorId, BigDecimal consultationFee) {
        this.doctorId = doctorId;
        updateFee(consultationFee); // Reuses your validation!
    }

    public void updateFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Fee cannot be negative");
        this.consultationFee = fee;
    }
}

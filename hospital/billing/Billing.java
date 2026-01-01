package hospital.billing;

public class Billing {

    public double calculateBill(double consultationFee, double totalOtherFees) {
        return consultationFee + totalOtherFees;
    }
}

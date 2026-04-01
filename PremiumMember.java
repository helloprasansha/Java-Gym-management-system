

public class PremiumMember extends GymMember {
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email,
                        String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.premiumCharge = 50000;
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    
    // Accessor methods
    public double getPremiumCharge() {
        return premiumCharge;
    }
    
    public String getPersonalTrainer() {
        return personalTrainer;
    }
    
    public boolean isFullPayment() {
        return isFullPayment;
    }
    
    public double getPaidAmount() {
        return paidAmount;
    }
    
    public double getDiscountAmount() {
        return discountAmount;
    }
    
    // Abstract method Implementation 
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
    }
    
    // Due amount paying method
    public String payDueAmount(double payment) {
        if (this.isFullPayment) {
            return "Payment is already complete.";
        }
        
        double totalPaid = this.paidAmount + payment;
        
        if (totalPaid > this.premiumCharge) {
            return "Payment amount exceeds the premium charge. Cannot process payment.";
        }
        
        this.paidAmount = totalPaid;
        
        if (this.paidAmount == this.premiumCharge) {
            this.isFullPayment = true;
        }
        
        double remainingAmount = this.premiumCharge - this.paidAmount;
        return "Payment successful. Remaining amount to be paid: " + remainingAmount;
    }
    
    // Discount calculation method
    public String calculateDiscount() {
        if (this.isFullPayment) {
            // 10% discount of premium charge
            this.discountAmount = this.premiumCharge * 0.1;
            return "Discount calculated successfully. Discount amount: " + this.discountAmount;
        } else {
            return "Full payment required for discount eligibility.";
        }
    }
    
    // Method to revert premium member
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    
    // Method to override display 
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Payment Status: " + (isFullPayment ? "Complete" : "Incomplete"));
        
        double remainingAmount = premiumCharge - paidAmount;
        System.out.println("Remaining Amount to be Paid: " + remainingAmount);
        
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
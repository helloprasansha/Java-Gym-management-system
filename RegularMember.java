

public class RegularMember extends GymMember {
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    // This is constructor
    public RegularMember(int id, String name, String location, String phone, String email,
                        String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
    }
    
    // These are accessor methods
    public int getAttendanceLimit() {
        return attendanceLimit;
    }
    
    public boolean isEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }
    
    public String getRemovalReason() {
        return removalReason;
    }
    
    public String getReferralSource() {
        return referralSource;
    }
    
    public String getPlan() {
        return plan;
    }
    
    public double getPrice() {
        return price;
    }
    
    //  Abstract method implementation
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
        
        // To check if eligible for upgrade
        if (this.attendance >= this.attendanceLimit) {
            this.isEligibleForUpgrade = true;
        }
    }
    
    // Plan price method
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1; // Invalid plan
        }
    }
    
    // This is the method to upgrade plan
    public String upgradePlan(String newPlan) {
        if (!this.isEligibleForUpgrade) {
            return "Member is not eligible for plan upgrade. Need to attend at least " + attendanceLimit + " times.";
        }
        
        if (newPlan.equalsIgnoreCase(this.plan)) {
            return "Member is already enrolled in " + newPlan + " plan.";
        }
        
        double newPrice = getPlanPrice(newPlan);
        
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }
        
        this.plan = newPlan.toLowerCase();
        this.price = newPrice;
        return "Plan successfully upgraded to " + newPlan + " with price " + newPrice;
    }
    
    // Revert regular member method
    public void revertRegularMember(String removalReason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }
    
    // Method to override display
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}

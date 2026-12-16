package pp;

public class EquipmentLoanRequest extends ServiceRequest implements Approvable{
	private String itemId;
	private int loanDays;
	public EquipmentLoanRequest(int id, String requesterName, String description, String submissionDate, String priority, String itemId, int loanDays) {
		super(id, requesterName, description, submissionDate, priority);
		this.itemId = itemId;
		this.loanDays = loanDays;
	}
	// Get method for the variables
	public String getItemId() {
		return itemId;
	}
	public int getLoanDays() {
		return loanDays;
	}
	// Returns the type of the service request
	public String getRequestType() {
		return "Equipment Loan";
	}
	// Estimated 1 hour to prepare the equipment and 0.5 per day to track and check it if it is broken
	public double calculateEstimatedHours() {
		double calc = 1 + loanDays * 0.5;
		return calc;
	}
	public String toString() {
		return super.toString() + " | Item Identifier: " + itemId + " | Loan Days: " + loanDays;
	}
	// An equipment loan can be approved only if the status is UNDER_REVIEW
	// And the loan days are less or equal to 21 days
	public boolean canBeApproved() {
		String st = super.getStatus();
		if (st.equals("UNDER_REVIEW") && loanDays <= 21) {
			return true;
		}
		return false;
	}
}

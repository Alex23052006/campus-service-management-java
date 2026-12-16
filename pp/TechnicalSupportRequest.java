package pp;

public class TechnicalSupportRequest extends ServiceRequest{
	private String urgency;
	public TechnicalSupportRequest(int id, String requesterName, String description, String submissionDate, String priority, String urgency) {
		super(id, requesterName, description, submissionDate, priority);
		this.urgency = urgency;
	}
	// Get method for the variable
	public String getUrgency() {
		return urgency;
	}
	// Returns the type of the service request
	public String getRequestType() {
		return "Technical Support";
	}
	// Returns the estimated hours, if the problem is urgent than we intervent faster
	public double calculateEstimatedHours() {
		double hours = 0;
		if (urgency.equals("CRITICAL")) {
			hours = 2;
		} else if (urgency.equals("HIGH")) {
			hours = 6;
		} else if (urgency.equals("MEDIUM")) {
			hours = 20;
		} else if (urgency.equals("LOW")) {
			hours = 30;
		}
		return hours;
	}
	public String toString() {
		return super.toString() + " | Urgency: " + urgency;
	}
}

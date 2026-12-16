package pp;

public abstract class ServiceRequest {
	private int id;
	private String requesterName, description, submissionDate, priority, status;
	public ServiceRequest(int id, String requesterName, String description, String submissionDate, String priority) {
		this.id = id;
		this.requesterName = requesterName;
		this.description = description;
		this.submissionDate = submissionDate;
		this.priority = priority;
		this.status = "SUBMITTED";
	}
	// Get methods for all variables
	public int getId() {
		return id;
	}
	public String getName() {
		return requesterName;
	}
	public String getDescription() {
		return description;
	}
	public String getSubmissionDate() {
		return submissionDate;
	}
	public String getPriority() {
		return priority;
	}
	public String getStatus() {
		return status;
	}
	// The set method for status when i need to switch it
	// It is protected because only the manager or the subclasses should be able to modify the status
	protected void setStatus(String status) {
		this.status = status;
	}
	// The two abstract methods that i would implement
	// Returns the type of the request
	public abstract String getRequestType();
	// Returns the estimated work hours, each request type calculates it differently
	public abstract double calculateEstimatedHours();
	// It indicates the polymorphism because it calls the 2 abstract methods
	// and it executes the subclass versions 
	public String toString() {
		return "ID: " + id + " | Type: " + getRequestType()
			+ " | Requester: " + requesterName + " | Description: " + description
			+ " | Priority: " + priority + " | Status: " + status
			+ " | Submitted: " + submissionDate + " | Estimated hours: " + calculateEstimatedHours();
	}
}

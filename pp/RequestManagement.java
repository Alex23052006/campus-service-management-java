package pp;

public interface RequestManagement {
	// Adds a request and it returns false if it is rejected
	public boolean addRequest(ServiceRequest request);
	// Returns the request with the given id or null if it doesnt exist
	public ServiceRequest findById(int id);
	// Changes the status for a request that is valid and return true if it worked
	// Or returns false if it doesnt work
	public boolean changeStatus(int id, String newStatus);
	// Sets the status to CANCELLED, or returns false if it wasnt allowed
	public boolean cancelRequest(int id);
}

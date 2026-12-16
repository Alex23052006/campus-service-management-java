package pp;
import java.util.ArrayList;
public class RequestManager implements RequestManagement{
	// Array list with all the requests and the counter for id
	private ArrayList<ServiceRequest> requests = new ArrayList<>();
	private int nextId = 0;
	// Object for the inner class to check the id and the room conflict
	RequestValidator validator = new RequestValidator();
	// Returns the request with the id or null if it doesnt exist
	public ServiceRequest findById(int id) {
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			int newId = a.getId();
			if (newId == id) {
				return a;
			}
		}
		return null;
	}
	// It generates the next id
	public int generateId() {
		nextId++;
		return nextId;
	}
	// Inner class that uses the requests list to validate the data
	private class RequestValidator {
		// Returns false if the id already exists
		public boolean uniqueId(int id) {
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				int newId = a.getId();
				if (newId == id) {
					return false;
				}
			}
			return true;
		}
		// Return true if the booking overlaps another one
		public boolean roomConflict(RoomBookingRequest newBooking) {
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				if ((a instanceof RoomBookingRequest) == false) {
					continue;
				}
				if (a.getStatus().equals("REJECTED") || a.getStatus().equals("CANCELLED")) {
					continue;
				}
				// Cast to see if it overlaps with another booking
				RoomBookingRequest b = (RoomBookingRequest) a;
				if (newBooking.overlapWith(b)) {
					return true;
				}
			}
			return false;
		}
	}
	// Adds a new request to the array list
	public boolean addRequest(ServiceRequest newRequest) {
		if (validator.uniqueId(newRequest.getId()) == false) {
			return false;
		}
		if (newRequest instanceof RoomBookingRequest) {
			// Cast to see if it overlaps with another booking
			RoomBookingRequest a = (RoomBookingRequest) newRequest;
			if (validator.roomConflict(a) == true) {
				return false;
			}
		}
		requests.add(newRequest);
		return true;
	}
	// Verify if the status can be changed from a(old status) 
	// to b(new status)
	private boolean validChange(String a, String b) {
		if (a.equals("SUBMITTED") && b.equals("UNDER_REVIEW")) {
			return true;
		}
		if (a.equals("UNDER_REVIEW") && (b.equals("APPROVED") || b.equals("REJECTED") || b.equals("COMPLETED"))) {
			return true;
		}
		if (a.equals("APPROVED") && b.equals("COMPLETED")) {
			return true;
		}
		return false;
	}
	// Change the status only if it is a valid one
	public boolean changeStatus(int id, String newStatus) {
		ServiceRequest a = findById(id);
		if (a == null) {
			return false;
		}
		if (validChange(a.getStatus(), newStatus) == false) {
			return false;
		}
		if (newStatus.equals("APPROVED")) {
			if ((a instanceof Approvable) == false) {
				return false;
			}
			Approvable b = (Approvable) a;
			if (b.canBeApproved() == false) {
				return false;
			}
		}
		// Approvable requests need to be APPROVED before they are COMPLETED
		if (newStatus.equals("COMPLETED") && a.getStatus().equals("UNDER_REVIEW") && (a instanceof Approvable)) {
			return false;
		}
		a.setStatus(newStatus);
		return true;
	}
	// Change the status of a request to CANCELLED
	public boolean cancelRequest(int id) {
		ServiceRequest a = findById(id);
		if (a == null) {
			return false;
		}
		// Only the SUBMITTED or UNDER_REVIEW can be CANCELLED
		// and they are not deleted
		if (a.getStatus().equals("SUBMITTED") == false && a.getStatus().equals("UNDER_REVIEW") == false) {
			return false;
		}
		a.setStatus("CANCELLED");
		return true;
	}
	// Display all the requests from the array list
	public void displayAll() {
		if (requests.size() == 0) {
			System.out.println("No requests registered");
		} else {
			for (int i = 0; i < requests.size(); i++) {
				System.out.println(requests.get(i));
			}
		}
	}
	// Display a request by the given id
	public void displayById(int id) {
		ServiceRequest a = findById(id);
		if (a == null) {
			System.out.println("Request with ID: " + id + " not found");
		} else {
			System.out.println(a);
		}
	}
	// Display the requests based on the requester name
	public void search(String name) {
		boolean found = false;
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			if (a.getName().equals(name)) {
				System.out.println(a);
				found = true;
			}
		}
		if (found == false) {
			System.out.println("No requests found for name: " + name);
		}
	}
	// Display the requests based on the type of request
	public void searchByType(String type) {
		boolean found = false;
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			if (a.getRequestType().equals(type)) {
				System.out.println(a);
				found = true;
			}
		}
		if (found == false) {
			System.out.println("No requests found for type: " + type);
		}
	}
	// Display the requests based on the priority
	public void searchByPriority(String priority) {
		boolean found = false;
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			if (a.getPriority().equals(priority)) {
				System.out.println(a);
				found = true;
			}
		}
		if (found == false) {
			System.out.println("No requests found for priority: " + priority);
		}
	}
	// Display the requests based on the status
	public void searchByStatus(String status) {
		boolean found = false;
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			if (a.getStatus().equals(status)) {
				System.out.println(a);
				found = true;
			}
		}
		if (found == false) {
			System.out.println("No requests found for status: " + status);
		}
	}
	// Overload method for search method with parameter "int id"
	// Display the request with the given id
	public void search(int id) {
		displayById(id);
	}
	// Display the summary of all the requests and the number of every type and status 
	public void displaySummary() {
		int submitted = 0, underReview = 0, approved = 0, rejected = 0, completed = 0, cancelled = 0;
		int room = 0, equipment = 0, technical = 0;
		for (int i = 0; i < requests.size(); i++) {
			ServiceRequest a = requests.get(i);
			String status = a.getStatus();
			String type = a.getRequestType();
			if (status.equals("SUBMITTED")) {
				submitted++;
			} else if (status.equals("UNDER_REVIEW")) {
				underReview++;
			} else if (status.equals("APPROVED")) {
				approved++;
			} else if (status.equals("REJECTED")) {
				rejected++;
			} else if (status.equals("COMPLETED")) {
				completed++;
			} else if (status.equals("CANCELLED")) {
				cancelled++;
			}
			if (type.equals("Room Booking")) {
				room++;
			} else if (type.equals("Equipment Loan")) {
				equipment++;
			} else if (type.equals("Technical Support")) {
				technical++;
			}
		}
		System.out.println("Total requests: " + requests.size());
		System.out.println("SUBMITTED: " + submitted);
		System.out.println("UNDER_REVIEW: " + underReview);
		System.out.println("APPROVED: " + approved);
		System.out.println("REJECTED: " + rejected);
		System.out.println("COMPLETED: " + completed);
		System.out.println("CANCELLED: " + cancelled);
		System.out.println("Room Booking: " + room);
		System.out.println("Equipment Loan: " + equipment);
		System.out.println("Technical Support: " + technical);
	}
	// Returns the list with all the requests, used by the GUI
	public ArrayList<ServiceRequest> getRequests() {
		return requests;
	}
	// Returns a list with the requests that have the given requester name
		public ArrayList<ServiceRequest> findByName(String name) {
			ArrayList<ServiceRequest> result = new ArrayList<>();
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				if (a.getName().equals(name)) {
					result.add(a);
				}
			}
			return result;
		}
		// Returns a list with the requests that have the given type
		public ArrayList<ServiceRequest> findByType(String type) {
			ArrayList<ServiceRequest> result = new ArrayList<>();
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				if (a.getRequestType().equals(type)) {
					result.add(a);
				}
			}
			return result;
		}
		// Returns a list with the requests that have the given priority
		public ArrayList<ServiceRequest> findByPriority(String priority) {
			ArrayList<ServiceRequest> result = new ArrayList<>();
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				if (a.getPriority().equals(priority)) {
					result.add(a);
				}
			}
			return result;
		}
		// Returns a list with the requests that have the given status
		public ArrayList<ServiceRequest> findByStatus(String status) {
			ArrayList<ServiceRequest> result = new ArrayList<>();
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				if (a.getStatus().equals(status)) {
					result.add(a);
				}
			}
			return result;
		}
		// Returns the summary as a text with the number of requests for every status and type
		public String getSummary() {
			int submitted = 0, underReview = 0, approved = 0, rejected = 0, completed = 0, cancelled = 0;
			int room = 0, equipment = 0, technical = 0;
			for (int i = 0; i < requests.size(); i++) {
				ServiceRequest a = requests.get(i);
				String status = a.getStatus();
				String type = a.getRequestType();
				if (status.equals("SUBMITTED")) {
					submitted++;
				} else if (status.equals("UNDER_REVIEW")) {
					underReview++;
				} else if (status.equals("APPROVED")) {
					approved++;
				} else if (status.equals("REJECTED")) {
					rejected++;
				} else if (status.equals("COMPLETED")) {
					completed++;
				} else if (status.equals("CANCELLED")) {
					cancelled++;
				}
				if (type.equals("Room Booking")) {
					room++;
				} else if (type.equals("Equipment Loan")) {
					equipment++;
				} else if (type.equals("Technical Support")) {
					technical++;
				}
			}
			String text = "Total requests: " + requests.size() + "\n\n";
			text = text + "SUBMITTED: " + submitted + "\n";
			text = text + "UNDER_REVIEW: " + underReview + "\n";
			text = text + "APPROVED: " + approved + "\n";
			text = text + "REJECTED: " + rejected + "\n";
			text = text + "COMPLETED: " + completed + "\n";
			text = text + "CANCELLED: " + cancelled + "\n\n";
			text = text + "Room Booking: " + room + "\n";
			text = text + "Equipment Loan: " + equipment + "\n";
			text = text + "Technical Support: " + technical;
			return text;
		}
}

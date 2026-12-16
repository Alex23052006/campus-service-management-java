package pp;

public class RoomBookingRequest extends ServiceRequest implements Approvable{
	private String roomId, date, startTime;
	private int durationMin;
	public RoomBookingRequest(int id, String requesterName, String description, String submissionDate, String priority,
								String roomId, String date, String startTime, int durationMin) {
		super(id, requesterName, description, submissionDate, priority);
		this.roomId = roomId;
		this.date = date;
		this.startTime = startTime;
		this.durationMin = durationMin;
	}
	// Get method for the variables
	public String getRoom() {
		return roomId;
	}
	public String getDate() {
		return date;
	}
	public String getStartTime() {
		return startTime;
	}
	public int getDuration() {
		return durationMin;
	}
	// Returns the type of the service request
	public String getRequestType() {
		return "Room Booking";
	}
	// Returns the estimated duration in hours
	public double calculateEstimatedHours() {
		return durationMin / 60.0;
	}
	// Converts the start time into minutes
	public int getStartMinutes() {
		int hours = (startTime.charAt(0) - '0') * 10 + (startTime.charAt(1) - '0');
		int minutes = (startTime.charAt(3) - '0') * 10 + (startTime.charAt(4) - '0');
		return hours * 60 + minutes;
	}
	// Returns the end of the booking in minutes from midnight
	public int getEndMinutes() {
		return getStartMinutes() + durationMin;
	}
	// Returns true if the booking overlaps another one
	public boolean overlapWith(RoomBookingRequest a) {
		if (roomId.equals(a.roomId) == false || date.equals(a.date) == false) {
			return false;
		}
		if (getStartMinutes() < a.getEndMinutes() && a.getStartMinutes() < getEndMinutes()) {
			return true;
		}
		return false;
	}
	public String toString() {
	    return super.toString() + " | Room: " + roomId + " | Date: " + date
	         + " | Start: " + startTime + " | Duration: " + durationMin + " min";
	}
	// A room booking can be approved only if the status is UNDER_REVIEW
	// and the duration in minutes is less or equal with 300
	public boolean canBeApproved() {
		String st = super.getStatus();
		if (st.equals("UNDER_REVIEW") && durationMin <= 300 ) {
			return true;
		}
		return false;
	}
}

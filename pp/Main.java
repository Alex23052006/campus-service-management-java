package pp;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		RequestManager manager = new RequestManager();
		boolean run = true;
		// The menu displays until the user chooses 0
		while (run == true) {
			System.out.println("Choose an option: ");
			System.out.println("1. Create request");
			System.out.println("2. Display all requests");
			System.out.println("3. Display request by ID");
			System.out.println("4. Search requests");
			System.out.println("5. Change request status");
			System.out.println("6. Cancel request");
			System.out.println("7. Display summary");
			System.out.println("0. Exit");
			int number;
			// If the input is not a number, it returns to the menu
			try {
				number = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				System.out.println("Invalid input, please enter a number");
				sc.nextLine();
				continue;
			}
			// Case to create a new request
			if (number == 1) {
				System.out.println("Choose a type of request: ");
				System.out.println("1. Room Booking");
				System.out.println("2. Equipment Loan");
				System.out.println("3. Technical Support");
				int nr_type;
				try {
					nr_type = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid choice, please enter a number");
					sc.nextLine();
					continue;
				}
				if (nr_type < 1 || nr_type > 3) {
					System.out.println("Please choose a number between 1-3");
					continue;
				}
				// Reads the common data for all the requests
				int id;
				String requesterName, description, submissionDate, priority;
				System.out.println("Enter requester name: ");
				requesterName = sc.nextLine().trim();
				if (requesterName.length() == 0) {
					System.out.println("Name cant be empty");
					continue;
				}
				System.out.println("Enter the description: ");
				description = sc.nextLine().trim();
				if (description.length() == 0) {
					System.out.println("Description cant be empty");
					continue;
				}
				System.out.println("Enter submission date(dd/mm/yyyy - format):");
				submissionDate = sc.nextLine().trim();
				// Verify the correct format of the date
				if (submissionDate.length() != 10 || submissionDate.charAt(2) != '/' || submissionDate.charAt(5) != '/') {
					System.out.println("Invalid date format");
					continue;
				} else {
					int verif = 0;
					for (int i = 0; i < submissionDate.length(); i++) {
						if (i == 2 || i == 5) {
							continue;
						} else {
							char c = submissionDate.charAt(i);
							if (c < '0' || c > '9') {
								verif = 1;
							}
						}
					}
					if (verif == 1) {
						System.out.println("Invalid date");
						continue;
					}
				}
				System.out.println("Enter priority(LOW/MEDIUM/HIGH): ");
				priority = sc.nextLine().trim();
				if (priority.equals("LOW") == false && priority.equals("MEDIUM") == false && priority.equals("HIGH") == false) {
					System.out.println("Invalid priority");
					continue;
				}
				// Reads the specific data for a room booking
				if (nr_type == 1) {
					String roomId, date, startTime;
					int duration;
					System.out.println("Enter the room ID: ");
					roomId = sc.nextLine().trim();
					if (roomId.length() == 0) {
						System.out.println("Room ID cant be empty");
						continue;
					}
					System.out.println("Enter the date to book(dd/mm/yyyy - format): ");
					date = sc.nextLine().trim();
					if (date.length() != 10 || date.charAt(2) != '/' || date.charAt(5) != '/') {
						System.out.println("Invalid date format");
						continue;
					} else {
						int verif2 = 0;
						for (int i = 0; i < date.length(); i++) {
							if (i == 2 || i == 5) {
								continue;
							} else {
								char c = date.charAt(i);
								if (c < '0' || c > '9') {
									verif2 = 1;
								}
							}
						}
						if (verif2 == 1) {
							System.out.println("Invalid date");
							continue;
						}
					}
					// Verify the correct format of the hour
					System.out.println("Enter the start time(hh:mm - format): ");
					startTime = sc.nextLine().trim();
					if (startTime.length() != 5 || startTime.charAt(2) != ':') {
						System.out.println("Invalid time format");
						continue;
					} else {
						int wrong = 0;
						for (int i = 0; i < startTime.length(); i++) {
							if (i == 2) {
								continue;
							} else {
								char c = startTime.charAt(i);
								if (c < '0' || c > '9') {
									wrong = 1;
								}
							}
						}
						if (wrong == 1) {
							System.out.println("Invalid time");
							continue;
						}
						// Verify that the user introduced a correct hour and minutes
						int hour = (startTime.charAt(0) - '0') * 10 + (startTime.charAt(1) - '0');
						int minutes = (startTime.charAt(3) - '0') * 10 + (startTime.charAt(4) - '0');
						if (hour < 0 || hour > 23 || minutes < 0 || minutes > 59) {
							System.out.println("Invalid time");
							continue;
						}
					}
					System.out.println("Enter a duration(in minutes): ");
					try {
						duration = sc.nextInt();
						sc.nextLine();
					} catch (Exception e) {
						System.out.println("Invalid input, please enter a number");
						sc.nextLine();
						continue;
					}
					if (duration <= 0) {
						System.out.println("Invalid duration");
						continue;
					}
					// After all the data are correct it generates the next unique id and calls the constructor
					id = manager.generateId();
					RoomBookingRequest room = new RoomBookingRequest(id, requesterName, description, submissionDate, priority, roomId, date, startTime, duration);
					if (manager.addRequest(room) == true ) {
						System.out.println("Room booking request added with ID " + id);
					} else {
						System.out.println("Room booking request rejected: the room is already booked at that time");
					}
				// Reads the specific data for equipment loan
				} else if (nr_type == 2) {
					String itemId;
					int loanDays;
					System.out.println("Enter the name of the item: ");
					itemId = sc.nextLine().trim();
					if (itemId.length() == 0) {
						System.out.println("Item identifier cant be empty");
						continue;
					}
					System.out.println("Enter the number of days: ");
					try {
						loanDays = sc.nextInt();
						sc.nextLine();
					} catch (Exception e) {
						System.out.println("Invalid input, please enter a number");
						sc.nextLine();
						continue;
					}
					if (loanDays <= 0) {
						System.out.println("Invalid number of days");
						continue;
					}
					// After all the data are correct it generates the next unique id and calls the constructor
					id = manager.generateId();
					EquipmentLoanRequest loan = new EquipmentLoanRequest(id, requesterName, description, submissionDate, priority, itemId, loanDays);
					if (manager.addRequest(loan) == true) {
						System.out.println("Equipment loan request added with ID " + id);
					} else {
						System.out.println("Equipment loan request cant be added");
					}
				// Reads the specific data for a technical support
				} else if (nr_type == 3) {
					String urgency;
					System.out.println("Enter the urgency(LOW/MEDIUM/HIGH/CRITICAL): ");
					urgency = sc.nextLine().trim();
					if (urgency.equals("LOW") == false && urgency.equals("MEDIUM") == false && urgency.equals("HIGH") == false && urgency.equals("CRITICAL") == false) {
						System.out.println("Invalid urgency type");
						continue;
					}
					// After all the data are correct it generates the next unique id and calls the constructor
					id = manager.generateId();
					TechnicalSupportRequest tech = new TechnicalSupportRequest(id, requesterName, description, submissionDate, priority, urgency);
					if (manager.addRequest(tech) == true) {
						System.out.println("Tech support request added with ID " + id);
					} else {
						System.out.println("Tech support request cant be added");
					}
				}
			// Display all the requests from the list
			} else if (number == 2) {
				manager.displayAll();
			// Display the request based on the given id
			} else if (number == 3) { 
				System.out.println("Enter ID: ");
				int id;
				try {
					id = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid ID, please enter a number");
					sc.nextLine();
					continue;
				}
				manager.search(id);
			// Search requests by requester name, type, priority or status
			} else if (number == 4) { 
				System.out.println("Choose a search type: ");
				System.out.println("1. Requester name");
				System.out.println("2. Request type");
				System.out.println("3. Priority");
				System.out.println("4. Status");
				int nr_search;
				try {
					nr_search = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid choice, please enter a number");
					sc.nextLine();
					continue;
				}
				if (nr_search < 1 || nr_search > 4) {
					System.out.println("Please choose a number between 1-4");
					continue;
				}
				// Reads all the data for every case of search requests
				// and treats the wrong cases with an explication
				if (nr_search == 1) {
					System.out.println("Enter name: ");
					String name;
					name = sc.nextLine().trim();
					manager.search(name);
				} else if (nr_search == 2) {
					System.out.println("Choose a type of request: ");
					System.out.println("1. Room Booking");
					System.out.println("2. Equipment Loan");
					System.out.println("3. Technical Support");
					int nr_type;
					try {
						nr_type = sc.nextInt();
						sc.nextLine();
					} catch (Exception e) {
						System.out.println("Invalid choice, please enter a number");
						sc.nextLine();
						continue;
					}
					String type = "";
					if  (nr_type == 1) {
						type = "Room Booking";
					} else if (nr_type == 2) {
						type = "Equipment Loan";
					} else if (nr_type == 3) {
						type = "Technical Support";
					} else {
						System.out.println("Please choose a number between 1-3");
						continue;
					}
					manager.searchByType(type);
				} else if (nr_search == 3) {
					System.out.println("Choose a priority for request: ");
					System.out.println("1. LOW");
					System.out.println("2. MEDIUM");
					System.out.println("3. HIGH");
					int nr_priority;
					try {
						nr_priority = sc.nextInt();
						sc.nextLine();
					} catch (Exception e) {
						System.out.println("Invalid choice, please enter a number");
						sc.nextLine();
						continue;
					}
					String priority = "";
					if (nr_priority == 1) {
						priority = "LOW";
					} else if (nr_priority == 2) {
						priority = "MEDIUM";
					} else if (nr_priority == 3) {
						priority = "HIGH";
					} else {
						System.out.println("Please choose a number between 1-3");
						continue;
					}
					manager.searchByPriority(priority);
				} else if (nr_search == 4) {
					System.out.println("Choose a status for request: ");
					System.out.println("1. SUBMITTED");
					System.out.println("2. UNDER_REVIEW");
					System.out.println("3. APPROVED");
					System.out.println("4. REJECTED");
					System.out.println("5. COMPLETED");
					System.out.println("6. CANCELLED");
					int nr_status;
					try {
						nr_status = sc.nextInt();
						sc.nextLine();
					} catch (Exception e) {
						System.out.println("Invalid choice, please enter a number");
						sc.nextLine();
						continue;
					}
					String status = "";
					if (nr_status == 1) {
						status = "SUBMITTED";
					} else if (nr_status == 2) {
						status = "UNDER_REVIEW";
					} else if (nr_status == 3) {
						status = "APPROVED";
					} else if (nr_status == 4) {
						status = "REJECTED";
					} else if (nr_status == 5) {
						status = "COMPLETED";
					} else if (nr_status == 6) {
						status = "CANCELLED";
					} else {
						System.out.println("Please choose a number between 1-6");
						continue;
					}
					manager.searchByStatus(status);
				}
			// Change the status of a request
			} else if (number == 5) { 
				System.out.println("Enter request ID to change status: ");
				int id;
				try {
					id = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid ID, please enter a number");
					sc.nextLine();
					continue;
				}
				if (manager.findById(id) == null) {
					System.out.println("Request with ID: " + id + " not found");
					continue;
				}
				System.out.println("Choose a new status: ");
				System.out.println("1. UNDER_REVIEW");
				System.out.println("2. APPROVED");
				System.out.println("3. REJECTED");
				System.out.println("4. COMPLETED");
				int nr_st;
				String status = "";
				try {
					nr_st = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid number for status, please enter a number");
					sc.nextLine();
					continue;
				}
				if (nr_st == 1) {
					status = "UNDER_REVIEW";
				} else if (nr_st == 2) {
					status = "APPROVED";
				} else if (nr_st == 3) {
					status = "REJECTED";
				} else if (nr_st == 4) {
					status = "COMPLETED";
				} else {
					System.out.println("Please enter a number between 1-4");
					continue;
				}
				// Verify if the change is a valid one and if not
				// It prints a message that helps the user understand the logic
				if (manager.changeStatus(id, status) == true) {
					System.out.println("Status changed to " + status);
				} else {
					System.out.println("Invalid status change, SUBMITTED -> UNDER_REVIEW/"
							+ "UNDER_REVIEW -> APPROVED or REJECTED or COMPLETED(only for tech support)/"
							+ "APPROVED -> COMPLETED, and only Room Booking and Equipment Loan can be APPROVED"
							+ "(max 21 days for equipment loan, max 300 min for room bookings)");
				}
			// Cancel a request, change the status to CANCELLED
			// if the rule is valid
			} else if (number == 6) { 
				System.out.println("Enter request ID to cancel: ");
				int id;
				try {
					id = sc.nextInt();
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid ID, please enter a number");
					sc.nextLine();
					continue;
				}
				if (manager.findById(id) == null) {
					System.out.println("Request with ID: " + id + " not found");
				} else if (manager.cancelRequest(id) == true) {
					System.out.println("Request " + id + " cancelled");
				} else {
					System.out.println("Request cant be cancelled, only SUBMITTED or UNDER_REVIEW requests can be CANCELLED");
				}
			// Display a summary of all the requests type and status
			} else if (number == 7) {	
				manager.displaySummary();
			// Exit the application
			} else if (number == 0) {
				System.out.println("Goodbye!");
				run = false;
			// It warns the user to choose a valid number
			} else {
				System.out.println("Please choose a number between 0-7");
			}
		}
		sc.close();
	}

}

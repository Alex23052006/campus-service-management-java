package pp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MainGUI {
	// Gives the same style to every button and changes the color when the mouse is over it
	public static void styleButton(JButton b) {
		Color blue = new Color(41, 128, 185);
		Color blueHover = new Color(52, 152, 219);
		b.setBackground(blue);
		b.setForeground(Color.WHITE);
		b.setFont(new Font("Segoe UI", Font.BOLD, 14));
		b.setFocusPainted(false);
		b.setBorderPainted(false);
		b.setOpaque(true);
		b.setCursor(new Cursor(Cursor.HAND_CURSOR));
		b.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				b.setBackground(blueHover);
			}
			public void mouseExited(MouseEvent e) {
				b.setBackground(blue);
			}
		});
	}

	// Writes a list of requests in the display area, one under the other, with toString
	public static void showList(JTextArea display, ArrayList<ServiceRequest> list) {
		if (list.size() == 0) {
			display.setText("No requests found");
			return;
		}
		String text = "";
		for (int i = 0; i < list.size(); i++) {
			text = text + list.get(i) + "\n\n";
		}
		display.setText(text);
	}

	public static void main(String[] args) {
		RequestManager manager = new RequestManager();

		// Main window
		JFrame frame = new JFrame("Campus Service Management");
		frame.setSize(1100, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout());

		// Buttons from the menu, the same options as in the CLI
		JButton addButton = new JButton("Create request");
		JButton displayButton = new JButton("Display all");
		JButton idButton = new JButton("Display by ID");
		JButton searchButton = new JButton("Search");
		JButton statusButton = new JButton("Change status");
		JButton cancelButton = new JButton("Cancel request");
		JButton summaryButton = new JButton("Summary");
		JButton exitButton = new JButton("Exit");

		// Menu on the left with the buttons one under the other
		Color dark = new Color(33, 47, 61);
		JPanel buttons = new JPanel(new GridLayout(0, 1, 0, 10));
		buttons.setBackground(dark);
		buttons.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		JButton[] all = {addButton, displayButton, idButton, searchButton, statusButton, cancelButton, summaryButton, exitButton};
		for (int i = 0; i < all.length; i++) {
			styleButton(all[i]);
			buttons.add(all[i]);
		}
		JPanel side = new JPanel(new BorderLayout());
		side.setBackground(dark);
		side.add(buttons, BorderLayout.NORTH);
		frame.add(side, BorderLayout.WEST);

		// Area in the center where the requests are displayed
		JTextArea display = new JTextArea("Choose an option from the menu");
		display.setEditable(false);
		display.setLineWrap(true);
		display.setWrapStyleWord(true);
		display.setFont(new Font("Consolas", Font.PLAIN, 14));
		display.setMargin(new Insets(10, 10, 10, 10));
		frame.add(new JScrollPane(display), BorderLayout.CENTER);

		// Create request: the user chooses the type and then completes one form with all the fields
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] types = {"Room Booking", "Equipment Loan", "Technical Support"};
				String type = (String) JOptionPane.showInputDialog(frame, "Choose a type of request:", "Create request",
						JOptionPane.PLAIN_MESSAGE, null, types, types[0]);
				if (type == null) {
					return;
				}
				// Fields for all the requests
				JTextField name = new JTextField();
				JTextField description = new JTextField();
				JTextField submissionDate = new JTextField();
				JComboBox<String> priority = new JComboBox<>(new String[] {"LOW", "MEDIUM", "HIGH"});
				// Fields for every type of request
				JTextField roomId = new JTextField();
				JTextField date = new JTextField();
				JTextField startTime = new JTextField();
				JTextField duration = new JTextField();
				JTextField itemId = new JTextField();
				JTextField loanDays = new JTextField();
				JComboBox<String> urgency = new JComboBox<>(new String[] {"LOW", "MEDIUM", "HIGH", "CRITICAL"});

				// The form with a label and a field on every row
				JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
				form.add(new JLabel("Requester name:"));
				form.add(name);
				form.add(new JLabel("Description:"));
				form.add(description);
				form.add(new JLabel("Submission date (dd/mm/yyyy):"));
				form.add(submissionDate);
				form.add(new JLabel("Priority:"));
				form.add(priority);
				if (type.equals("Room Booking")) {
					form.add(new JLabel("Room ID:"));
					form.add(roomId);
					form.add(new JLabel("Date to book (dd/mm/yyyy):"));
					form.add(date);
					form.add(new JLabel("Start time (hh:mm):"));
					form.add(startTime);
					form.add(new JLabel("Duration (in minutes):"));
					form.add(duration);
				} else if (type.equals("Equipment Loan")) {
					form.add(new JLabel("Name of the item:"));
					form.add(itemId);
					form.add(new JLabel("Number of days:"));
					form.add(loanDays);
				} else {
					form.add(new JLabel("Urgency:"));
					form.add(urgency);
				}
				int result = JOptionPane.showConfirmDialog(frame, form, "Create " + type,
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (result != JOptionPane.OK_OPTION) {
					return;
				}

				// Verify the common data
				String n = name.getText().trim();
				String desc = description.getText().trim();
				String sDate = submissionDate.getText().trim();
				String p = (String) priority.getSelectedItem();
				if (n.length() == 0 || desc.length() == 0) {
					JOptionPane.showMessageDialog(frame, "Name and description cant be empty");
					return;
				}
				if (InputValidator.validDate(sDate) == false) {
					JOptionPane.showMessageDialog(frame, "Invalid submission date, use dd/mm/yyyy");
					return;
				}

				// Verify the specific data and call the constructor
				ServiceRequest request;
				if (type.equals("Room Booking")) {
					String room = roomId.getText().trim();
					String d = date.getText().trim();
					String start = startTime.getText().trim();
					int dur;
					if (room.length() == 0) {
						JOptionPane.showMessageDialog(frame, "Room ID cant be empty");
						return;
					}
					if (InputValidator.validDate(d) == false) {
						JOptionPane.showMessageDialog(frame, "Invalid date to book, use dd/mm/yyyy");
						return;
					}
					if (InputValidator.validTime(start) == false) {
						JOptionPane.showMessageDialog(frame, "Invalid start time, use hh:mm (00:00 - 23:59)");
						return;
					}
					try {
						dur = Integer.parseInt(duration.getText().trim());
					} catch (Exception ex) {
						JOptionPane.showMessageDialog(frame, "Invalid duration, please enter a number");
						return;
					}
					if (dur <= 0) {
						JOptionPane.showMessageDialog(frame, "Invalid duration");
						return;
					}
					request = new RoomBookingRequest(manager.generateId(), n, desc, sDate, p, room, d, start, dur);
				} else if (type.equals("Equipment Loan")) {
					String item = itemId.getText().trim();
					int days;
					if (item.length() == 0) {
						JOptionPane.showMessageDialog(frame, "Item cant be empty");
						return;
					}
					try {
						days = Integer.parseInt(loanDays.getText().trim());
					} catch (Exception ex) {
						JOptionPane.showMessageDialog(frame, "Invalid number of days, please enter a number");
						return;
					}
					if (days <= 0) {
						JOptionPane.showMessageDialog(frame, "Invalid number of days");
						return;
					}
					request = new EquipmentLoanRequest(manager.generateId(), n, desc, sDate, p, item, days);
				} else {
					String u = (String) urgency.getSelectedItem();
					request = new TechnicalSupportRequest(manager.generateId(), n, desc, sDate, p, u);
				}

				if (manager.addRequest(request) == true) {
					JOptionPane.showMessageDialog(frame, type + " request added with ID " + request.getId());
					showList(display, manager.getRequests());
				} else {
					JOptionPane.showMessageDialog(frame, "Room booking request rejected: the room is already booked at that time");
				}
			}
		});

		// Display all the requests
		displayButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showList(display, manager.getRequests());
			}
		});

		// Display the request with the given ID
		idButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JTextField idField = new JTextField();
				JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
				form.add(new JLabel("Request ID:"));
				form.add(idField);
				int result = JOptionPane.showConfirmDialog(frame, form, "Display by ID",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (result != JOptionPane.OK_OPTION) {
					return;
				}
				int id;
				try {
					id = Integer.parseInt(idField.getText().trim());
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(frame, "Invalid ID, please enter a number");
					return;
				}
				ServiceRequest a = manager.findById(id);
				if (a == null) {
					JOptionPane.showMessageDialog(frame, "Request with ID: " + id + " not found");
				} else {
					display.setText(a.toString());
				}
			}
		});

		// Search: first the user chooses the criterion, then completes only the field for it
		searchButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] criteria = {"Requester name", "Request type", "Priority", "Status"};
				String c = (String) JOptionPane.showInputDialog(frame, "Choose a search type:", "Search requests",
						JOptionPane.PLAIN_MESSAGE, null, criteria, criteria[0]);
				if (c == null) {
					return;
				}
				// The form has only the field for the chosen criterion
				JTextField name = new JTextField();
				JComboBox<String> options;
				if (c.equals("Request type")) {
					options = new JComboBox<>(new String[] {"Room Booking", "Equipment Loan", "Technical Support"});
				} else if (c.equals("Priority")) {
					options = new JComboBox<>(new String[] {"LOW", "MEDIUM", "HIGH"});
				} else {
					options = new JComboBox<>(new String[] {"SUBMITTED", "UNDER_REVIEW", "APPROVED", "REJECTED", "COMPLETED", "CANCELLED"});
				}
				JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
				form.add(new JLabel(c + ":"));
				if (c.equals("Requester name")) {
					form.add(name);
				} else {
					form.add(options);
				}
				int result = JOptionPane.showConfirmDialog(frame, form, "Search by " + c,
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (result != JOptionPane.OK_OPTION) {
					return;
				}
				if (c.equals("Requester name")) {
					String n = name.getText().trim();
					if (n.length() == 0) {
						JOptionPane.showMessageDialog(frame, "Name cant be empty");
						return;
					}
					showList(display, manager.findByName(n));
				} else if (c.equals("Request type")) {
					showList(display, manager.findByType((String) options.getSelectedItem()));
				} else if (c.equals("Priority")) {
					showList(display, manager.findByPriority((String) options.getSelectedItem()));
				} else {
					showList(display, manager.findByStatus((String) options.getSelectedItem()));
				}
			}
		});

		// Change the status of a request using the rules from the manager
		statusButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JTextField idField = new JTextField();
				JComboBox<String> status = new JComboBox<>(new String[] {"UNDER_REVIEW", "APPROVED", "REJECTED", "COMPLETED"});
				JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
				form.add(new JLabel("Request ID:"));
				form.add(idField);
				form.add(new JLabel("New status:"));
				form.add(status);
				int result = JOptionPane.showConfirmDialog(frame, form, "Change request status",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (result != JOptionPane.OK_OPTION) {
					return;
				}
				int id;
				try {
					id = Integer.parseInt(idField.getText().trim());
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(frame, "Invalid ID, please enter a number");
					return;
				}
				if (manager.findById(id) == null) {
					JOptionPane.showMessageDialog(frame, "Request with ID: " + id + " not found");
					return;
				}
				String s = (String) status.getSelectedItem();
				if (manager.changeStatus(id, s) == true) {
					JOptionPane.showMessageDialog(frame, "Status changed to " + s);
					showList(display, manager.getRequests());
				} else {
					JOptionPane.showMessageDialog(frame, "Invalid status change\n\n"
							+ "SUBMITTED -> UNDER_REVIEW\n"
							+ "UNDER_REVIEW -> APPROVED or REJECTED\n"
							+ "UNDER_REVIEW -> COMPLETED (only for tech support)\n"
							+ "APPROVED -> COMPLETED\n\n"
							+ "Only Room Booking (max 300 min) and Equipment Loan (max 21 days) can be APPROVED");
				}
			}
		});

		// Cancel a request, only SUBMITTED or UNDER_REVIEW requests can be cancelled
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JTextField idField = new JTextField();
				JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
				form.add(new JLabel("Request ID:"));
				form.add(idField);
				int result = JOptionPane.showConfirmDialog(frame, form, "Cancel request",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (result != JOptionPane.OK_OPTION) {
					return;
				}
				int id;
				try {
					id = Integer.parseInt(idField.getText().trim());
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(frame, "Invalid ID, please enter a number");
					return;
				}
				if (manager.findById(id) == null) {
					JOptionPane.showMessageDialog(frame, "Request with ID: " + id + " not found");
				} else if (manager.cancelRequest(id) == true) {
					JOptionPane.showMessageDialog(frame, "Request " + id + " cancelled");
					showList(display, manager.getRequests());
				} else {
					JOptionPane.showMessageDialog(frame, "Request cant be cancelled, only SUBMITTED or UNDER_REVIEW requests can be CANCELLED");
				}
			}
		});

		// Display the summary of all the requests
		summaryButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display.setText(manager.getSummary());
			}
		});

		// Exit the application
		exitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});

		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}
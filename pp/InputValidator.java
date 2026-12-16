package pp;

public class InputValidator {
	// Checks the format dd/mm/yyyy
	public static boolean validDate(String d) {
		if (d.length() != 10 || d.charAt(2) != '/' || d.charAt(5) != '/') {
			return false;
		}
		for (int i = 0; i < d.length(); i++) {
			if (i == 2 || i == 5) {
				continue;
			}
			if (d.charAt(i) < '0' || d.charAt(i) > '9') {
				return false;
			}
		}
		return true;
	}
	// Checks the format hh:mm, hour 0-23 and minutes 0-59
	public static boolean validTime(String t) {
		if (t.length() != 5 || t.charAt(2) != ':') {
			return false;
		}
		for (int i = 0; i < t.length(); i++) {
			if (i == 2) {
				continue;
			}
			if (t.charAt(i) < '0' || t.charAt(i) > '9') {
				return false;
			}
		}
		int hour = (t.charAt(0) - '0') * 10 + (t.charAt(1) - '0');
		int minutes = (t.charAt(3) - '0') * 10 + (t.charAt(4) - '0');
		return hour <= 23 && minutes <= 59;
	}
}
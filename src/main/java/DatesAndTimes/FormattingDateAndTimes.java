package DatesAndTimes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormattingDateAndTimes {
	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter format = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		String formatted = now.format(format);
		System.out.println("Formatted Date Time: " + formatted);
	}
}

package DatesAndTimes;

import java.time.LocalDate;

public class SubstractingDaysMonthsYears {
	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		LocalDate nextWeek = today.plusDays(7);
		LocalDate lastMonth = today.minusMonths(1);
		
		System.out.println("Today: " + today);
		System.out.println("Next Week: " + nextWeek);
		System.out.println("Last Month: " + lastMonth);
	}
}

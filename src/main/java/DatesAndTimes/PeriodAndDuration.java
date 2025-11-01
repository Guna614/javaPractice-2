package DatesAndTimes;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class PeriodAndDuration {
	public static void main(String[] args) {
		LocalDate d1 = LocalDate.of(2020, 1, 1);
		LocalDate d2 = LocalDate.now();
		
		Period p = Period.between(d1, d2);
		
		System.out.println("period " +p.getYears()+ " years: " + p.getMonths() + " months " + p.getDays() + " days");
		
		LocalTime t1 = LocalTime.of(9, 0);
		LocalTime t2 = LocalTime.now();
		Duration d = Duration.between(t1, t2);
		System.out.println("Duration in hours " + d.toHours());
		System.out.println("Duration in minutes " + d.toMinutes());
	}
}

package DatesAndTimes;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeZones {
	public static void main(String[] args) {
        ZonedDateTime zoneTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("Current Time in India: " + zoneTime);
	}
}
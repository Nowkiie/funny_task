package check_shedule;

import java.time.LocalTime;

public record Event(String name, LocalTime start, LocalTime end) {
}

package check_shedule;

import java.time.Duration;
import java.time.LocalTime;
import java.util.EnumMap;

import check_shedule.Event;
import check_shedule.PartDay;

public class Handler {
	Handler(){
		schedule = new EnumMap<>(PartDay.class);	
		makeShedule();
	}
	
	public void checkSchedule(LocalTime timeNow) {
		PartDay now = convertTime(timeNow);
		printCurrentEvent(now);
		checkInterval(timeNow, schedule.get(now).start());
	}
	
	private void printCurrentEvent(PartDay now) {
		System.out.print(schedule.get(now).name());
	}
	
	private void checkInterval(LocalTime now, LocalTime nextEventTime) {
		Duration interval = Duration.between(nextEventTime, now);
		if (interval.toMinutes() <30) {
			System.out.println("Hurry up");
		}
		else
		{
			System.out.println("Alright");
		}
	}
	
	private PartDay convertTime(LocalTime time) {
		if (time.isBefore(LocalTime.NOON)) return PartDay.morning;
	    if (time.isBefore(LocalTime.of(15, 0))) return PartDay.afternoon;
	    return PartDay.evening;
	}
	
	private void makeShedule() {
		schedule.put(PartDay.morning, new Event("Разборки", LocalTime.of(9, 0), LocalTime.of(12, 0)));
		schedule.put(PartDay.afternoon, new Event("Обед", LocalTime.of(12, 0), LocalTime.of(15, 0)));
		schedule.put(PartDay.evening, new Event("Терапия", LocalTime.of(15, 0), LocalTime.of(19, 0)));
	}
	
	private EnumMap<PartDay,Event> schedule;
}

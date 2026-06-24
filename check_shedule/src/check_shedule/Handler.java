package check_shedule;

import java.time.LocalTime;
import java.util.EnumMap;

import check_shedule.Event;
import check_shedule.PartDay;

public class Handler {
	Handler(){
		schedule = new EnumMap<>(PartDay.class);	
	}
	
	
	private void makeShedule() {
		schedule.put(PartDay.morning, new Event("Разборки", LocalTime.of(9, 0), LocalTime.of(12, 0)));
		schedule.put(PartDay.afternoon, new Event("Обед", LocalTime.of(12, 0), LocalTime.of(15, 0)));
		schedule.put(PartDay.evening, new Event("Терапия", LocalTime.of(15, 0), LocalTime.of(19, 0)));
	}
	
	private EnumMap<PartDay,Event> schedule;
}

package coffee_statistic;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import coffee_statistic.Day;

public class Statist {

	public Statist() {
		coffeeDiary = new HashMap<>();
		createDiary();
	}

	public void sortByCount() {
		Map<String, Long> statistic = coffeeDiary.entrySet().stream()
				.collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.counting()));

		statistic.forEach((key, value) -> {
			System.out.println("key:" + key + " value:" + value);
		});
	}

	private void createDiary() {
		coffeeDiary.put(Day.MONDAY, "latte");
		coffeeDiary.put(Day.TUESDAY, "espresso");
		coffeeDiary.put(Day.WEDNESDAY, "сappuccino");
		coffeeDiary.put(Day.THURSDAY, "latte");
		coffeeDiary.put(Day.FRIDAY, "latte");
	}

	private Map<Day, String> coffeeDiary;
}

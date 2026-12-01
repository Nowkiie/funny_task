package collection_excercise;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import collection_excercise.CoffeeEntry;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<CoffeeEntry> coffeeLog = List.of(new CoffeeEntry(LocalDate.of(2026, 6, 1), "Эспрессо"),
				new CoffeeEntry(LocalDate.of(2026, 6, 1), "Латте"),
				new CoffeeEntry(LocalDate.of(2026, 6, 2), "Американо"),
				new CoffeeEntry(LocalDate.of(2026, 6, 8), "Эспрессо"),
				new CoffeeEntry(LocalDate.of(2026, 6, 8), "Эспрессо"),
				new CoffeeEntry(LocalDate.of(2026, 6, 9), "Капучино"));

		Map<DayOfWeek, List<String>> statistic = coffeeLog.stream().collect(Collectors.groupingBy(
				data -> data.date().getDayOfWeek(), Collectors.mapping(CoffeeEntry::beverage, Collectors.toList())));
		
		System.out.println(statistic);
	}

}

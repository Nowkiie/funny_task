package coffee_detective;

import java.util.Map;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "Every Breath You Take";
		Map<Character, Long> letterCounts = sentence.chars()
				.mapToObj(c -> (char) c)
				.filter(c -> Character.isLetter(c))
				.collect(Collectors.groupingBy(c -> Character.toLowerCase(c), Collectors.counting()));

		letterCounts.forEach((key, value) -> System.out.println("'" + key + ":" + value + "'"));
	}

}

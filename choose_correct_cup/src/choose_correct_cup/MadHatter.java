package choose_correct_cup;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

import choose_correct_cup.Shufflable;
import choose_correct_cup.Cup;
import choose_correct_cup.Beverages;

public class MadHatter implements Shufflable, Calculatable {

	public MadHatter(int cupsCount) {
		cups = new ArrayList<Cup>();
		stat = new Stats();
		initCups(cupsCount);
	}

	public Boolean checkAnswer(int numberCup) {
		int recalulateNumber = numberCup - 1;
		Boolean result;
		if (cups.get(recalulateNumber).getBeverage() == Beverages.coffee) {
			System.out.println("О нет, ты угадала");
			result = Boolean.TRUE;
		} else {
			System.out.println("Ошибка, ошибка, ошибка");
			result = Boolean.FALSE;
		}
		sayAnswer();
		shuffle(cups);
		updateStatistic(result, stat);
		return result;
	}

	private void initCups(int cupsCount) {

		Supplier<Beverages> chooseBeverages = () -> {
			Random random = new Random();
			int numberBeverage = random.nextInt(1, 3);
			Beverages beverage = Beverages.values()[numberBeverage];
			return beverage;
		};

		Boolean thereIsCoffee = false;
		for (int i = 0; i < cupsCount; i++) {
			Beverages choosenBeverages = chooseBeverages.get();
			if (choosenBeverages == Beverages.coffee) 
				thereIsCoffee = true;
			if (!thereIsCoffee && i == cupsCount-1) {
				cups.add(new Cup(Beverages.coffee));
			}
			else
			{
				cups.add(new Cup(choosenBeverages));
			}
			
		}
	}

	private void sayAnswer() {
		cups.forEach((Cup cup) -> {
			System.out.println(cup.getBeverage());
		});
	}

	private List<Cup> cups;
	private Stats stat;
}

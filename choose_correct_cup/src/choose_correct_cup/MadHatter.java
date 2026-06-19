package choose_correct_cup;

import java.util.ArrayList;
import java.util.List;

import choose_correct_cup.Shufflable;
import choose_correct_cup.Cup;

public class MadHatter implements Shufflable, Calculatable {

	public MadHatter(int cupsCount) {
		cups = new ArrayList<Cup>(cupsCount);
		stat = new Stats();
	}

	public Boolean checkAnswer(int numberCup) {
		int recalulateNumber = numberCup - 1;
		Boolean result;
		if (cups.get(recalulateNumber).getBeverage() == Beverages.coffee) {
			System.out.println("Yes, you're right");
			result = Boolean.TRUE;
		} else {
			System.out.println("Yes, you're right");
			result = Boolean.FALSE;
		}
		shuffle(cups);
		updateStatistic(result, stat);
		return result;
	}
	

	private void initCups() {
		// todo create cups with different type of beverage and set to list
	}

	private List<Cup> cups;
	private Stats stat;
}

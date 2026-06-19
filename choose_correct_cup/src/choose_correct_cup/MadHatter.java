package choose_correct_cup;

import java.util.ArrayList;
import java.util.List;

import choose_correct_cup.Shufflable;
import choose_correct_cup.Cup;

public class MadHatter implements Shufflable {

	public MadHatter(int cupsCount) {
		cups = new ArrayList<Cup>(cupsCount);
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
		return result;
	}

	private void initCups() {
		// todo create cups with different type of beverage and set to list
	}

	private List<Cup> cups;
}

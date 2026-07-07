package choose_correct_cup;

import choose_correct_cup.Beverages;

public class Cup {
	public Beverages getBeverage() {
		return beverage;
	}

	public Cup(Beverages beverage) {
		this.beverage = beverage;
	}
	
	private Beverages beverage;
}

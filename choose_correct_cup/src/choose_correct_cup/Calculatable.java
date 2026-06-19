package choose_correct_cup;

import choose_correct_cup.Stats; 

public interface Calculatable {
	public default void updateStatistic(Boolean resultOfChoose, Stats currentStatistic) {
		if (resultOfChoose) {
			currentStatistic.addWin();
		}
		else
		{
			currentStatistic.addLosses();
		}
	}
}

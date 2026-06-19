package choose_correct_cup;

import choose_correct_cup.Alisa;
import choose_correct_cup.MadHatter;

public class Main {

	public static void main(String[] args) {
		
		int cupsCount =3;
		int minNumberOfCup = 1;
		int maxNumberOfCup = cupsCount;
		
		Alisa alisa = new Alisa();
		MadHatter hatter = new MadHatter(cupsCount);
		
		int countRound = 5;
		
		for (int i=0; i<countRound; i++) {
			int numberOfChoose = alisa.choose(minNumberOfCup, maxNumberOfCup);
			hatter.checkAnswer(numberOfChoose);
		}
	}

}

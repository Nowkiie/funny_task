package choose_correct_cup;

import java.util.Scanner;
import java.util.function.Supplier;

public interface Choosable {
	public default int choose(int downLimitValue, int upperLimitValue) {

		int number;
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("Выбери номер кружки в диапазоне от " + downLimitValue + " до" + upperLimitValue);
			try {
				number = Integer.parseInt(scanner.nextLine());
				if (number >= downLimitValue && number<=upperLimitValue) {
					return number;
				}
				else {
					System.out.println("Число указано не из заданного диапазона");
				}
			} catch (NumberFormatException e) {
				System.out.println("Введите число");
			}
		}

	}
}

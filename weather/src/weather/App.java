package weather;

import weather.*;
import java.util.Scanner;

public class App {

	public static void main(String[] args) {

		DailyWeather today = new DailyWeather();
		Scanner in = new Scanner(System.in);
		System.out.println("Today is Rainy(TRUE, FALSE)");
		Boolean isRainy = in.nextBoolean();
		System.out.println("Today is Windy(TRUE, FALSE)");
		Boolean isWindy = in.nextBoolean();
		System.out.println("Today is Cold(TRUE, FALSE)");
		Boolean isCold = in.nextBoolean();
		System.out.println("Today is High Humidity(TRUE, FALSE)");
		Boolean isHumidity = in.nextBoolean();

		today.setIsCold(isCold);
		today.setIsRainy(isRainy);
		today.setIsHighHumidity(isHumidity);
		today.setIsWindy(isWindy);

		Predictor predictor = new Predictor(today);
		System.out.println(predictor.tommorrowWeather());
	}

}

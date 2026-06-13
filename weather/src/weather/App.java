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
		
		System.out.print(isRainy);
		System.out.print(isWindy);
	}

}

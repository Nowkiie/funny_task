package choose_correct_cup;

import java.util.Collections;
import java.util.List;

public interface Shufflable {
	public default void shuffle(List<Cup> objects) {
		System.out.println("Change places");
		Collections.shuffle(objects);
	}
}

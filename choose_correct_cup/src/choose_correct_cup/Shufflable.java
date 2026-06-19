package choose_correct_cup;

import java.util.ArrayList;
import java.util.Collections;

public interface Shufflable {
	public default void shuffle(ArrayList<Object> objects) {
		Collections.shuffle(objects);
	}
}

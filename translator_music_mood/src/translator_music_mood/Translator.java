package translator_music_mood;

import java.util.EnumMap;
import java.util.function.Supplier;

import translator_music_mood.Song;

public class Translator {
	
	public Translator() {
		workoutPlan.put(Song.Dynamic, ()->"Кардио");
		workoutPlan.put(Song.Slowly, ()->"Растяжка");
		workoutPlan.put(Song.Hard, ()->"Силовая");
	}
	
	public String getWorkoutPlane(Song song) {
		return workoutPlan.get(song).get();
	}

	private EnumMap<Song, Supplier<String>> workoutPlan = new EnumMap<>(Song.class);
}

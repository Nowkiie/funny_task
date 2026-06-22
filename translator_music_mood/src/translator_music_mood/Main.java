package translator_music_mood;

import java.util.Random;

import translator_music_mood.Translator;

public class Main {

	public static void main(String[] args) {
		Translator translator = new Translator();
		System.out.println(translator.getWorkoutPlane(Song.values()[new Random().nextInt(Song.values().length)]));
	}

}

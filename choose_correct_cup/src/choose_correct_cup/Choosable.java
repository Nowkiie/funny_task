package choose_correct_cup;

public interface Choosable {
	public default int choose(int downLimitValue, int upperLimitValue) {
		//todo: read information from console, check this enter and return result if it's good
		return -1;
	}
}

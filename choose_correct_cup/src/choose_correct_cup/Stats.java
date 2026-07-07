package choose_correct_cup;

public class Stats {
	
	public void addWin() {
		win++;
	}
	
	public void addLosses() {
		losses++;
	}
	
	public int getWin() {
		return win;
	}
	public int getLosses() {
		return losses;
	}
	private int win=0;
	private int losses=0;
}

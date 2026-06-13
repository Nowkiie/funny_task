package weather;

import weather.DailyWeather;

public class Predictor {
	public Predictor(DailyWeather today) {
		this.today = today;
		tommorow = new DailyWeather();
		
		handleRainyWeather();
		handleTemperature();
		handleWindy();
		handleHumidity();
	}
	
	public DailyWeather tommorrowWeather() {
		return tommorow;
	}
	
	private void handleRainyWeather()
	{
		if (today.getIsRainy()) {
			tommorow.setIsCold(Boolean.TRUE);
		}
		else {
			tommorow.setIsWindy(Boolean.TRUE);
		}
	}
	
	private void handleTemperature() {
		if (today.getIsCold()) {
			tommorow.setIsHighHumidity(Boolean.TRUE);
		}
		else
		{
			tommorow.setIsWindy(Boolean.FALSE);
		}
	}
	
	private void handleWindy() {
		if (!today.getIsWindy()) {
			tommorow.setIsCold(Boolean.FALSE);
			tommorow.setIsHighHumidity(Boolean.TRUE);
			tommorow.setIsRainy(Boolean.TRUE);
		}
		else{
			tommorow.setIsHighHumidity(Boolean.FALSE);
			tommorow.setIsRainy(Boolean.TRUE);
		}
	}
	
	private void handleHumidity() {
		if (today.getIsHighHumidity())
		{
			tommorow.setIsHighHumidity(today.getIsHighHumidity());
		}
	}
	private DailyWeather today;
	private DailyWeather tommorow;
}

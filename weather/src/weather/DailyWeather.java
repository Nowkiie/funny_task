package weather;

public class DailyWeather {
	public Boolean getIsWindy() {
		return isWindy;
	}
	public void setIsWindy(Boolean isWindy) {
		this.isWindy = isWindy;
	}
	public Boolean getIsRainy() {
		return isRainy;
	}
	public void setIsRainy(Boolean isRainy) {
		this.isRainy = isRainy;
	}
	public Boolean getIsCold() {
		return isCold;
	}
	public void setIsCold(Boolean isCold) {
		this.isCold = isCold;
	}
	public Boolean getIsHighHumidity() {
		return isHighHumidity;
	}
	public void setIsHighHumidity(Boolean isHighHumidity) {
		this.isHighHumidity = isHighHumidity;
	}
	
	private Boolean isWindy;
	private Boolean isRainy;
	private Boolean isCold;
	private Boolean isHighHumidity;
}

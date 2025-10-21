package clima;

public class ClimaFuturo {
	private double tempMax;
	private double tempMin;
	private long precipChanceMax;
	private String data;
	
	public double getTempMax() {
		return tempMax;
	}
	public void setTempMax(double tempMax) {
		this.tempMax = tempMax;
	}
	
	
	public double getTempMin() {
		return tempMin;
	}
	public void setTempMin(double tempMin) {
		this.tempMin = tempMin;
	}
	
	
	public double getPrecipChanceMax() {
		return precipChanceMax;
	}
	public void setPrecip(long precipChanceMax) {
		this.precipChanceMax = precipChanceMax;
	}

	
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}


}

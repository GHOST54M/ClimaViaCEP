package clima;

public class Clima {
	private static double tempAtual;
	private static double veloMaxVento;
	private static double precipChanceMax;
	
	public static double getTempMax() {
		return tempAtual;
	}
	
	public void setTempMax(double tempMax) {
		Clima.tempAtual = tempMax;
	}
	
	public static double getVeloMaxVento() {
		return veloMaxVento;
	}
	
	public void setVeloMaxVento(double wind_spd) {
		Clima.veloMaxVento = wind_spd;
	}
	
	public static double getPrecipChanceMax() {
		return precipChanceMax;
	}
	
	public void setPrecip(double precipChanceMax) {
		Clima.precipChanceMax = precipChanceMax;
	}


}

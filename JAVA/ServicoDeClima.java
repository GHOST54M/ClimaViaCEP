package clima;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import cep.ServicoLatLong;


import java.net.HttpURLConnection;


public class ServicoDeClima {

	public static void BuscarClima(double latitude, double longitude) throws Exception {
		double latitude1 = latitude;
		double longitude1 = longitude;

        String urlDoServico = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude1 + "&longitude=" + longitude1 + "&current=temperature_2m,precipitation,wind_speed_10m";
        
        HttpURLConnection apiConnection = ServicoLatLong.fetchApiResponse(urlDoServico);   

        if(apiConnection.getResponseCode() != 200){
            System.out.println("Error: Could not connect to API");
            return;
        }


        String jsonResponse = ServicoLatLong.readApiResponse(apiConnection);

        JSONParser parser = new JSONParser();
        JSONObject resultsJsonObj = (JSONObject) parser.parse(jsonResponse);
        JSONObject currentWeatherJson = (JSONObject) resultsJsonObj.get("current");

        
        Clima clima = new Clima();
        double tempmax = (double) currentWeatherJson.get("temperature_2m");
		clima.setTempMax(tempmax);
		
		double windSpeed = (double) currentWeatherJson.get("precipitation");
		clima.setPrecip(windSpeed);
		
		double veloMax = (double) currentWeatherJson.get("wind_speed_10m");
		clima.setVeloMaxVento(veloMax);

   
        
}
}

	

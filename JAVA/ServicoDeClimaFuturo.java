package clima;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import cep.ServicoLatLong;

public class ServicoDeClimaFuturo {
	public static List<ClimaFuturo> BuscarClimaFuturo(double latitude, double longitude) throws Exception {
		double latitude1 = latitude;
		double longitude1 = longitude;

        String urlDoServico = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude1 + "&longitude=" + longitude1 + "&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max&timezone=America%2FSao_Paulo&forecast_days=7";
        
        HttpURLConnection apiConnection = ServicoLatLong.fetchApiResponse(urlDoServico);   

        if(apiConnection.getResponseCode() != 200){
            System.out.println("Error: Could not connect to API");
            return new ArrayList<>();  // Retorna uma lista vazia em caso de erro
        }


        String jsonResponse = ServicoLatLong.readApiResponse(apiConnection);

        JSONParser parser = new JSONParser();
        
        JSONObject resultsJsonObj = (JSONObject) parser.parse(jsonResponse);
        JSONObject currentWeatherJson = (JSONObject) resultsJsonObj.get("daily");
        
        JSONArray dataArray = (JSONArray) currentWeatherJson.get("time");
        
        JSONArray tempMaxArray = (JSONArray) currentWeatherJson.get("temperature_2m_max");
        JSONArray tempMinArray = (JSONArray) currentWeatherJson.get("temperature_2m_min");
        JSONArray precipProbabilityArray = (JSONArray) currentWeatherJson.get("precipitation_probability_max");
        
        

		List<ClimaFuturo> climaFuturoList = new ArrayList<>();
		        
        for (int i = 0; i < tempMaxArray.size(); i++) {
            ClimaFuturo climafuturo = new ClimaFuturo();
            
            String data = (String) dataArray.get(i);
            // Converter a string para um objeto LocalDate
            LocalDate dataformatada = LocalDate.parse(data);
            
            // Definir o formato de saída desejado: DD/MM/AAAA
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            
            // Converter o objeto LocalDate para uma string no formato desejado
            String dataFormatada1 = dataformatada.format(formatter);
            climafuturo.setData(dataFormatada1);
            
            double tempMax = (double) tempMaxArray.get(i);
            climafuturo.setTempMax(tempMax);
            
            double tempMin = (double) tempMinArray.get(i);
            climafuturo.setTempMin(tempMin);
            
            long precipProbability = (long) precipProbabilityArray.get(i);
            climafuturo.setPrecip(precipProbability);
            
            climaFuturoList.add(climafuturo);
            
        }
   
        return climaFuturoList;
}
}

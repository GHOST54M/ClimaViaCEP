package cep;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;


public class ServicoLatLong {
	public static void BuscarLatLong(String cidade) {

			try {
                // Get location data
                JSONObject cityLocationData = (JSONObject) getLocationData(cidade);
                double latitude = (double) cityLocationData.get("latitude");
                double longitude = (double) cityLocationData.get("longitude");
                
                
				Endereco.setLatitude(latitude);
				Endereco.setLongitude(longitude);
				System.out.println(latitude);
				System.out.println(longitude);
			

        }catch(Exception e){
            e.printStackTrace();
        }
    }
	
	 private static JSONObject getLocationData(String cidade){
		 cidade = cidade.replaceAll(" ", "+");

	        String urlString = "https://geocoding-api.open-meteo.com/v1/search?name=" +
	        		cidade + "&count=1&language=en&format=json";

	        try{

	            HttpURLConnection apiConnection = fetchApiResponse(urlString);
	            if(apiConnection.getResponseCode() != 200){
	                System.out.println("Error: Could not connect to API");
	                return null;
	            }

	            String jsonResponse = readApiResponse(apiConnection);

	            // 3. Parse the string into a JSON Object
	            JSONParser parser = new JSONParser();
	            JSONObject resultsJsonObj = (JSONObject) parser.parse(jsonResponse);

	            // 4. Retrieve Location Data
	            JSONArray locationData = (JSONArray) resultsJsonObj.get("results");
	            return (JSONObject) locationData.get(0);

	        }catch(Exception e){
	            e.printStackTrace();
	        }
	        return null;
	    }
	 
	  public static String readApiResponse(HttpURLConnection apiConnection) {
	        try {
	            // Create a StringBuilder to store the resulting JSON data
	            StringBuilder resultJson = new StringBuilder();

	            // Create a Scanner to read from the InputStream of the HttpURLConnection
	            Scanner scanner = new Scanner(apiConnection.getInputStream());

	            // Loop through each line in the response and append it to the StringBuilder
	            while (scanner.hasNext()) {
	                // Read and append the current line to the StringBuilder
	                resultJson.append(scanner.nextLine());
	            }

	            // Close the Scanner to release resources associated with it
	            scanner.close();

	            // Return the JSON data as a String
	            return resultJson.toString();

	        } catch (IOException e) {
	            // Print the exception details in case of an IOException
	            e.printStackTrace();
	        }

	        // Return null if there was an issue reading the response
	        return null;
	    }
	  
	    public static HttpURLConnection fetchApiResponse(String urlString){
	        try{
	            // attempt to create connection
	            URL url = new URL(urlString);
	            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

	            // set request method to get
	            conn.setRequestMethod("GET");

	            return conn;
	        }catch(IOException e){
	            e.printStackTrace();
	        }

	        // could not make connection
	        return null;
	    }

	}
	
	
	


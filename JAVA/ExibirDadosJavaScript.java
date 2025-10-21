package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import clima.Clima;
import clima.ClimaFuturo;
import clima.ServicoDeClima;
import clima.ServicoDeClimaFuturo;

@WebServlet("/ExibirDadosJavaScript")

public class ExibirDadosJavaScript extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
    	response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = request.getReader().readLine()) != null) {
            sb.append(line);
        }
        String jsonString = sb.toString();

        JsonObject jsonObject = JsonParser.parseString(jsonString).getAsJsonObject();

        double latitude = jsonObject.get("latitude").getAsDouble();
        double longitude = jsonObject.get("longitude").getAsDouble();

        
      //Cria uma lista para armazenar os dados
      		List<ClimaFuturo> climaFuturoList = new ArrayList<>();
      		try {
      			climaFuturoList = ServicoDeClimaFuturo.BuscarClimaFuturo(latitude, longitude);
      		}catch (Exception e) {
      		
      			e.printStackTrace();
      		}
               
        try {
            ServicoDeClima.BuscarClima(latitude, longitude);
            
            HttpSession session = request.getSession();
    	
    		
            double temperatura = Clima.getTempMax();
            double wind_spd = Clima.getVeloMaxVento();
            double chuva = Clima.getPrecipChanceMax();
            
    		session.setAttribute("climaFuturoList", climaFuturoList);
            session.setAttribute("temperatura", temperatura);
            session.setAttribute("wind_spd", wind_spd);
            session.setAttribute("chuva", chuva);

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
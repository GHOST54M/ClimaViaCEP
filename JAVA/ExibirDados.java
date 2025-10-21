package servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import bdd.coletardados;
import cep.Endereco;
import cep.ServicoDeCep;
import cep.ServicoLatLong;
import clima.Clima;
import clima.ClimaFuturo;
import clima.ServicoDeClima;
import clima.ServicoDeClimaFuturo;
@WebServlet("/ExibirDados")

public class ExibirDados extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExibirDados() {
        super();
 
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String cep = request.getParameter("cep");
		
		Endereco endereco = null;
		try {
			 endereco = ServicoDeCep.buscaEnderecoPelo(cep);

		} catch (Exception e) {
		
			e.printStackTrace();
		}
		

		String bairro = endereco.getBairro();
		String localidade = endereco.getLocalidade();
		
		ServicoLatLong.BuscarLatLong(localidade);
		
		String uf = endereco.getUf();
		double latitude = endereco.getLatitude();
		double longitude = endereco.getLongitude();
		

		try {
		ServicoDeClima.BuscarClima(latitude, longitude);
		}catch (Exception e) {
		
			e.printStackTrace();
		}
		
	    //Cria uma lista para armazenar os dados
  		List<ClimaFuturo> climaFuturoList = new ArrayList<>();
  		try {
  			climaFuturoList = ServicoDeClimaFuturo.BuscarClimaFuturo(latitude, longitude);
  		}catch (Exception e) {
  		
  			e.printStackTrace();
  		}

		double temperatura = Clima.getTempMax();
		double windwind_spd = Clima.getVeloMaxVento();
		double chuva = Clima.getPrecipChanceMax();
		
		
		HttpSession session = request.getSession();
		session.setAttribute("cep", cep);
		session.setAttribute("bairro", bairro);
		session.setAttribute("localidade", localidade);
		session.setAttribute("uf", uf);
		session.setAttribute("climaFuturoList", climaFuturoList);

		session.setAttribute("temperatura", temperatura);
		session.setAttribute("wind_spd", windwind_spd);
		session.setAttribute("chuva", chuva);
		
		String data = pegardata.obterDataAtual();
		
		coletardados coletardados = new coletardados();
		coletardados.inserirDados(cep, temperatura, data);
		
		response.sendRedirect("climaAtual.jsp");
		
	}

}

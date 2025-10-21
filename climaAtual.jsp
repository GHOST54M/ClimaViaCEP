<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="clima.ClimaFuturo" %>
<!DOCTYPE html>
<html>
<head>
		<link rel="stylesheet" type="text/css" href="estiloPadrao.css">

		<link rel="preconnect" href="https://fonts.googleapis.com">
		<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
		<link href="https://fonts.googleapis.com/css2?family=Cabin:ital,wght@0,400..700;1,400..700&display=swap" rel="stylesheet">
		
        <meta name="viewport" content="width=device-width, initial-scale=1">
		<meta charset="ISO-8859-1">
		
			<title>Clima atual</title>
			
		<style>
		a{
			text-decoration: none;
			font-size: 25px;
		    transition-property: width;
		    transition: 0.4s;
		 }
		 
		a:hover{
			color: #FFFFFF;
		    text-decoration: none;
		 }
		</style>
		
</head>
<body>

<script src="localizacaoSemRed.js"></script>
<script src="data.js"></script>

<header>
	<img src="logo1.png">
	<h1>Clima ViaCEP</h1>
</header>


<main>

<section class="secao-formulario">

<div class="titulo-secao-formulario">
<h2>Buscar clima:</h2>
</div>
			<form id="cepForm" method="post">
			    <input type="text" id="cep" class="campo" name="cep"  placeholder="CEP no formato: (XXXXXXXX)" required>
			    <br>
			    <label>
			    
			    <div class="posicionamento-suporte">
			    <div class="checkbox">
					<input type="checkbox" id="aceito" name="aceito" required>
					Eu aceito compartilhar o meu CEP!
					</label>
				</div>	
				<div class="botoes-formulario">
			   		<button type="submit" id="enviarA" class="botao botao-ver-clima">Ver clima</button>
			   		<br>
					<button type="submit" id="enviarC" class="botao botao-historico">Histórico</button>
				</div>
				</div>
			</form>
			
	</section>
	
<section class="secao-clima-atual">
	<div class="titulo-secao-clima-atual">
		<h2>Clima de hoje em:</h2>
		<%	String localidade = (String)session.getAttribute("localidade");
			String bairro = (String)session.getAttribute("bairro"); 
			
			if(localidade == null || bairro == null){
				 out.println("CEP incorreto ou inexistente!");
			}else{
		%>
		<div class="respostaTexto"><%= localidade %></div>
		<div class="respostaTexto"><%= bairro %></div>
	
	</div>
	<div class="caixa_de_resposta_clima_atual">

			<% 
			Double temperatura = (Double) session.getAttribute("temperatura");
			Double wind_spd = (Double) session.getAttribute("wind_spd");
			Double chuva = (Double) session.getAttribute("chuva");
			
			if (temperatura == null || wind_spd == null || chuva == null) {
			    out.println("Dados climáticos não disponíveis.");
			} else {
			%>
			<div class="dados-clima-atual">
			    <div class="respostaTextoClima"><img src="temperatura.png"><p class="clima"><%= temperatura %>°C</p></div>
			    <div class="respostaTextoClima"><img src="vento.png"><p class="clima"><%= wind_spd %>Km/h</p></div>
			    <div class="respostaTextoClima"><img src="chuva.png"><p class="clima"><%= chuva %>%</p></div>
			</div>
			<% 
			}
			%>	
		</div>
		
		<div class="caixa_de_resposta_data">
			<div id="time"></div>
			<div id="date"></div>
		</div>

</section>

<section class="secao-clima-futuro">
	<div class="caixa_de_resposta_clima_futuro">
		<h2>Previsão para os próximos dias:</h2>
			<div class="conjuntoObjetoResposta">
            <% 
            List<ClimaFuturo> climaFuturoList = (List<ClimaFuturo>) session.getAttribute("climaFuturoList");
            if(climaFuturoList != null && !climaFuturoList.isEmpty()) {
                for(int i = 0; i < climaFuturoList.size(); i++) {
                    ClimaFuturo clima = climaFuturoList.get(i);
            %>
                    <div class="objetoResposta">
                        <p class="data_futura"><%= clima.getData() %>:</p>
                        <div class="respostaTexto"><img src="seta-azul.png"><p><%= clima.getTempMin() %>°C </p></div>
                        <div class="respostaTexto"><img src="seta-vermelha.png"><p><%= clima.getTempMax() %>°C </p></div>                   
                        <div class="respostaTexto"><img src="chuva.png"><p><%= clima.getPrecipChanceMax() %>% </p></div>
                    </div>
            <% 
                }
            } else {
            %>
                <p>Não há previsão disponível.</p>
            <% 
            }
            %>
		</div>
        </div>
</section>
		<%
		} 
		%>
<script src="redirecionamentoServico.js"></script>

<section class="secao-botao-voltar">
	<a href="index.jsp" >Voltar</a>
</section>
</main>


<footer>
</footer>

</body>
</html>
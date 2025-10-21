<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
		<link rel="stylesheet" type="text/css" href="estiloPadrao.css">
		
	<link rel="preconnect" href="https://fonts.googleapis.com">
		<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
		<link href="https://fonts.googleapis.com/css2?family=Cabin:ital,wght@0,400..700;1,400..700&display=swap" rel="stylesheet">

        <meta name="viewport" content="width=device-width, initial-scale=1">       
		<meta charset="ISO-8859-1">
		
			<title>Previsão do tempo</title>
			
		<style>
			.area_formulario{
			width: 100%;
    		display: flex;
    		justify-content: center;
			}
			
			#cepForm{
			    margin-top: 40px;
                margin-bottom: 40px;
                padding: 30px;
                border-radius: 15px;
                display: flex;
                flex-direction:column;
                background-color: #ffffff;
			}
			
			#cepForm > label
            {
                font-size: 25px;
                border-left: 3px solid black;
                padding-left: 6px;
                margin-left: 15px;
            }
           
            .campo{
                width: 400px;
                height: 50px;
                margin: 10px 20px 20px 20px;
                padding: 5px;
                font-size: 21px;
                border-radius: 15px;
            }

            .botao{
                position: relative;
                margin: auto;
                margin-bottom: 10px;
   				margin-top: 20px;
                width: 265px;
                height: 70px;
                padding: 10px;
                font-size: 25px;
                font-weight: 700;
                border: none;
                border-radius: 35px;

            }
            

		</style>
		
</head>
<body>
<script src="localizacaoComRed.js"></script>
<header>
<img src="logo1.png">
<h1>Clima ViaCEP</h1>
</header>


<main>
	<section class="area_formulario">
	
			<form id="cepForm" method="post">
			
			    <label for="cep">Digite o seu CEP:</label>
			    <input type="text" id="cep" class="campo" name="cep"  placeholder="CEP no formato: (XXXXXXXX)" required>
			    
			    <span id="cepValidationMessage" style="color: red;"></span>
			    
			    <br><br>			    

				    <label>
					    <input type="checkbox" id="aceito" name="aceito" required>
					        Eu aceito compartilhar o meu CEP!
				    </label>
		    
			    <button type="submit" id="enviarA" class="botao botao-ver-clima">Ver clima</button>
			   	<button type="submit" id="enviarC" class="botao botao-historico">Histórico</button>
			</form>
			
	</section>
<script src="redirecionamentoServico.js"></script>

</main>

<footer>
</footer>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
		<link rel="stylesheet" type="text/css" href="estiloPadrao.css">
		
		<link rel="preconnect" href="https://fonts.googleapis.com">
		<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
		<link href="https://fonts.googleapis.com/css2?family=Cabin:ital,wght@0,400..700;1,400..700&display=swap" rel="stylesheet">
		
        <meta name="viewport" content="width=device-width, initial-scale=1">       
		<meta charset="ISO-8859-1">
<title>Histórico</title>

			<style>
		.resposta, .botao_voltar{
			width: 100%;
    		display: flex;
    		justify-content: center;
    		margin-top: 30px;
		}
		
		.caixa_de_resposta{
			background-color: #ffffff;
			padding: 30px;
			border-radius: 15px;
			box-shadow:
                0px 0px 16.6px rgba(0, 0, 0, 0.156),
                0px 0px 25px rgba(0, 0, 0, 0.3) ;
		}
		
		.caixa_de_resposta > p{
			padding: 5px;
			font-size: 30px;
			font-weight: 700;
		}
		
		.respostaTexto,.respostaTextoClima{
			padding: 5px;
			padding-left: 20px;
		}
		
		.clima{
			font-size: 25px;
			font-weight: 700;		
		}
		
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
			
		 table > tbody> tr > td{
		 	padding: 10px;
		 	text-align: center;
		 	border-collapse: collapse;
		 	border: 1px solid transparent;
		 	background-color: #ffffff;
		 }

		table > tbody > tr > th{
			padding: 10px 20px;
			font-size: 23px;
			font-weight: bold;
			text-transform: uppercase;
			background-color: var(--cor-secundaria);
		}
	 
		
		</style>
</head>
<body>
<header>
	<img src="logo1.png">
	<h1>Clima ViaCEP</h1>
	
</header>

<main>

<section class="resposta">

	<h1>Dados climáticos</h1>
	
</section>

<section class="resposta">
    
    <table>
        <%
            List<String[]> tableData = (List<String[]>) request.getAttribute("tableData");
            if (tableData != null) {
                for (int i = 0; i < tableData.size(); i++) {
                    String[] row = tableData.get(i);
                    out.println("<tr>");
                    for (String cell : row) {
                        if (i == 0) {
                            out.println("<th>" + cell + "</th>");
                        } else {
                            out.println("<td>" + cell + "</td>");
                        }
                    }
                    out.println("</tr>");
                }
            } else{
                out.println("<tr><td colspan='100%'>Não temos informações disponíveis.</td></tr>");
            }
        %>
    </table>
    
</section>

<section class="botao_voltar">
	<a href="index.jsp">Voltar</a>
</section>

</main>

<footer></footer>

</body>
</html>
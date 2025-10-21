package servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.xdevapi.Statement;

import bdd.cnx;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ExibirBanco")
public class ExibirBanco extends HttpServlet {
    private static final long serialVersionUID = 1L;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExibirBanco() {
        super();
 
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
    	String cep = request.getParameter("cep");
    	
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            // Conexão com o banco
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = cnx.getConnection();

            //Consulta o banco
            String query = "SELECT * FROM dadosclima WHERE cep = ?";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, cep);
            resultSet = preparedStatement.executeQuery();


            int contador = resultSet.getMetaData().getColumnCount();
            List<String[]> tableData = new ArrayList<>();

  
            String[] nomedascolunas = new String[contador];
            for (int i = 1; i <= contador; i++) {
            	nomedascolunas[i - 1] = resultSet.getMetaData().getColumnName(i);
            }
            tableData.add(nomedascolunas);

            // Adiciona os dados na tabela
            while (resultSet.next()) {
            	
                String[] dadosClimaticos = new String[contador];
                for (int i = 1; i <= contador; i++) {
                	dadosClimaticos[i - 1] = resultSet.getString(i);
                }
                tableData.add(dadosClimaticos);
                
            }

            // Define atributo da requisição
            request.setAttribute("tableData", tableData);

            // Encaminha para a página histórico
            RequestDispatcher dispatcher = request.getRequestDispatcher("historico.jsp");
            dispatcher.forward(request, response);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement  != null) preparedStatement .close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}


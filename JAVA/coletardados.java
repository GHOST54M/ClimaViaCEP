package bdd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class coletardados {

    public void inserirDados(String cep, double temperatura, String data) {
        String checkSql = "SELECT COUNT(*) FROM dadosclima WHERE cep = ? AND data = ?";
        String insertSql = "INSERT INTO dadosclima (cep, temperatura, data) VALUES (?, ?, ?)";

        try (Connection connection = cnx.getConnection();
             PreparedStatement checkStatement = connection.prepareStatement(checkSql);
             PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

            // Verificar se já existe um registro com o mesmo CEP na mesma data
            checkStatement.setString(1, cep);
            checkStatement.setString(2, data);
            ResultSet resultSet = checkStatement.executeQuery();

            if (resultSet.next() && resultSet.getInt(1) == 0) {
                // Não existe registro, então insira os novos dados
                insertStatement.setString(1, cep);
                insertStatement.setDouble(2, temperatura);
                insertStatement.setString(3, data);

                int rowsInserted = insertStatement.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Um novo registro foi inserido com sucesso!");
                }
            } else {
                System.out.println("Registro já existe para o mesmo CEP e data. Nenhuma inserção realizada.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

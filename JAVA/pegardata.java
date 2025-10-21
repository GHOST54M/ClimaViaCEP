package servlet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class pegardata {
	public static String obterDataAtual() {
		// Obtém a data atual
        LocalDate dataAtual = LocalDate.now();
        
        // Define o formato desejado
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        // Formata a data
        String dataFormatada = dataAtual.format(formatter);
        
        return dataFormatada;
    }
    
}

document.getElementById("cepForm").addEventListener("submit", function(event) {

	event.preventDefault(); 
    
    if (!document.getElementById("aceito").checked) {
        alert("Por favor, aceite os termos e condições.");
        return;
    }
    
    var cep = document.getElementById("cep").value;
    
    if (!validarCEP(cep)) {
        alert("O CEP deve ser escrito extamente no formato (XXXXXXXX)");
        return;
    }

	function validarCEP(cep) {
        return /^\d{8}$/.test(cep);
    }
    
    if (event.submitter.id === "enviarA") {
        // Envia para página ver clima atual
        enviarParaPagina("ExibirDados", cep);
    } else{
    	//Envia para a página histórico
        enviarParaPagina("ExibirBanco", cep);    	
    }
});

function enviarParaPagina(pagina, cep) {
    var form = document.createElement("form");
    form.method = "post";
    form.action = pagina;

    var input = document.createElement("input");
    input.type = "hidden";
    input.name = "cep";
    input.value = cep;
    
    form.appendChild(input);
    document.body.appendChild(form);

    form.submit();
}
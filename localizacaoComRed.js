function solicitarGeolocalizacao() {
    navigator.geolocation.getCurrentPosition(sucesso, erro);
}

function sucesso(posicao) {
    var latitude = posicao.coords.latitude;
    var longitude = posicao.coords.longitude;
    console.log(latitude, longitude);
    console.log(window.location.href);

    // Enviar os dados para o servidor
    fetch('ExibirDadosJavaScript', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            latitude: latitude,
            longitude: longitude
        })
    }).then(response => {
        if (response.ok) {
            console.log('Dados enviados com sucesso');
            window.location.href = "climaAtualSemCEP.jsp";

        } else {
            console.log('Falha ao enviar dados');
        }
    }).catch(error => {
        console.error('Erro:', error);
    });
}

function erro(err) {
    console.log(err);
}

// Chamar a função para solicitar a geolocalização ao carregar a página
solicitarGeolocalizacao();

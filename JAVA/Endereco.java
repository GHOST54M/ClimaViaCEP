package cep;

public class Endereco {
	
	private String logradouro;
	private String uf;
	private String bairro;
    private String localidade;
	private static double latitude;
    private static double longitude;
    
    public String getLogradouro() {
		return logradouro;
	}
    
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	
	public String getUf() {
		return uf;
	}
	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getBairro() {
		return bairro;
	}
	
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	
	public String getLocalidade() {
		return localidade;
	}
	
	public void setLocalidade(String localidade) {
		this.localidade = localidade;
	}
	
    public double getLatitude() {
		return latitude;
	}

	public static void setLatitude(double latitude) {
		Endereco.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public static void setLongitude(double longitude) {
		Endereco.longitude = longitude;
	}

	
	
	  @Override
		public String toString() {
			return "Endereco [logradouro = " + logradouro + ",Unidade Federativa = "+ uf+ ", bairro = " + bairro + ", localidade = " + localidade + "]";
		}

  
}
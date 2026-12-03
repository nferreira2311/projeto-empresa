package br.com.contmatic.prova.constantes;

public final class EnderecoConstantes {

	private EnderecoConstantes() {

	}
	
	public static final String FORMATO_CEP = "\\d{5}-?\\d{3}";
	
	public static final int TAMANHO_LOGRADOURO_MINIMO = 2;
	
	public static final int TAMANHO_LOGRADOURO_MAXIMO = 100;
	
	public static final int TAMANHO_COMPLEMENTO_MINIMO = 0;
	
	public static final int TAMANHO_COMPLEMENTO_MAXIMO = 50;
	
	public static final int TAMANHO_BAIRRO_MINIMO = 2;
	
	public static final int TAMANHO_BAIRRO_MAXIMO = 100; 
	
	public static final int TAMANHO_CIDADE_MINIMO = 2;
	
	public static final int TAMANHO_CIDADE_MAXIMO = 100;
	
	public static final String SIGLAS_ESTADOS_VALIDAS = "AC|AL|AP|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PR|PE|PI|RJ|RN|RS|RO|RR|SC|SP|SE|TO";
	
	public static final String CAMPO_LOGRADOURO = "logradouro";
	
	public static final String CAMPO_NUMERO = "numero";
	
	public static final String CAMPO_COMPLEMENTO = "complemento";
	
	public static final String CAMPO_BAIRRO = "bairro";
	
	public static final String CAMPO_CIDADE = "cidade";
	
	public static final String CAMPO_ESTADO = "estado";
	
	public static final String CAMPO_CEP = "cep";

}
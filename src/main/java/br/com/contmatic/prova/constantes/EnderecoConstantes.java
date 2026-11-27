package br.com.contmatic.prova.constantes;

public final class EnderecoConstantes {

	private EnderecoConstantes() {

	}
	
	public static final int TAMANHO_CEP = 8;
	
	public static final int TAMANHO_LOGRADOURO_MAXIMO = 100;
	
	public static final int TAMANHO_COMPLEMENTO_MAXIMO = 50; 
	
	public static final int TAMANHO_BAIRRO_MAXIMO = 100; 
	
	public static final int TAMANHO_CIDADE_MAXIMO = 100;
	
	public static final String SIGLAS_ESTADOS_VALIDAS = "AC|AL|AP|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PR|PE|PI|RJ|RN|RS|RO|RR|SC|SP|SE|TO";
	
	public static final int NUMERO_MINIMO = 1;
	
	public static final String MENSAGEM_CEP_OBRIGATORIO = "O CEP deve ser informado!";

	public static final String MENSAGEM_CEP_INVALIDO = "O CEP deve conter 8 dígitos!";

	public static final String MENSAGEM_LOGRADOURO_OBRIGATORIO = "O logradouro deve ser informado!";

	public static final String MENSAGEM_LOGRADOURO_TAMANHO_MAXIMO = "O logradouro deve ter no máximo 100 caracteres!";

	public static final String MENSAGEM_NUMERO_OBRIGATORIO = "O número deve ser informado!";

	public static final String MENSAGEM_NUMERO_INVALIDO = "O número deve ser maior que zero!";

	public static final String MENSAGEM_COMPLEMENTO_TAMANHO_MAXIMO = "O complemento deve ter no máximo 50 caracteres!";

	public static final String MENSAGEM_BAIRRO_OBRIGATORIO = "O bairro deve ser informado!";

	public static final String MENSAGEM_BAIRRO_TAMANHO_MAXIMO = "O bairro deve ter no máximo 100 caracteres!";

	public static final String MENSAGEM_CIDADE_OBRIGATORIO = "A cidade deve ser informada!";

	public static final String MENSAGEM_CIDADE_TAMANHO_MAXIMO = "A cidade deve ter no máximo 100 caracteres!";

	public static final String MENSAGEM_ESTADO_OBRIGATORIO = "O Estado deve ser informado!";

	public static final String MENSAGEM_ESTADO_INVALIDO = "O Estado deve corresponder a uma UF brasileira!";

}
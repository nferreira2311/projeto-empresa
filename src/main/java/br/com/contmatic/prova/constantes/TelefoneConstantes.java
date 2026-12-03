package br.com.contmatic.prova.constantes;

public final class TelefoneConstantes {
	
	private TelefoneConstantes() {
	}
	
	public static final int TAMANHO_DDD = 2;
	
	public static final int TAMANHO_NUMERO_MINIMO = 8;
	
	public static final int TAMANHO_NUMERO_MAXIMO = 9;

	public static final String FORMATO_DDD = "\\d{2}";
	
	public static final String FORMATO_NUMERO = "\\d{8,9}";
	
	public static final String CAMPO_DDD = "ddd";
	
	public static final String CAMPO_NUMERO = "numero";

}
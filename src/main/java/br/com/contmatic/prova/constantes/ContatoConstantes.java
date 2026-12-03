package br.com.contmatic.prova.constantes;

public final class ContatoConstantes {
	
	private ContatoConstantes() { 
	}

    public static final int TAMANHO_NOME_MINIMO = 2;
	
    public static final int TAMANHO_NOME_MAXIMO = 100;

    public static final int TAMANHO_EMAIL_MINIMO = 6;
	
    public static final int TAMANHO_EMAIL_MAXIMO = 100;

    public static final String FORMATO_EMAIL = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public static final int TAMANHO_CARGO_MINIMO = 2;
	
    public static final int TAMANHO_CARGO_MAXIMO = 50;
	
    public static final String CAMPO_NOME = "nome";
	
    public static final String CAMPO_EMAIL = "email";
	
    public static final String CAMPO_CARGO = "cargo";
    
    public static final String CAMPO_TELEFONES = "telefones";

}
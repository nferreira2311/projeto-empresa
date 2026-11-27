package br.com.contmatic.prova.constantes;

public final class EmpresaConstantes {// final: impede que a classe seja herdada
	
	private EmpresaConstantes() { // nao dá pra criar objetos dessa classe	

	}
	
	public static final int TAMANHO_CNPJ = 14;
	
	public static final int TAMANHO_RAZAO_SOCIAL_MINIMO = 2;
	
	public static final int TAMANHO_RAZAO_SOCIAL_MAXIMO = 100;

	public static final String MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA =
            "A razão social deve ser informada!";

    public static final String MENSAGEM_RAZAO_SOCIAL_TAMANHO_MINIMO =
            "A razão social deve ter no mínimo 2 caracteres!";

    public static final String MENSAGEM_RAZAO_SOCIAL_TAMANHO_MAXIMO =
            "A razão social deve ter no máximo 100 caracteres!";
    

}
package br.com.contmatic.prova.constantes;

public final class CnpjConstantes {

    public static final int TAMANHO_CNPJ = 14;

    private static final int[] PESOS_PRIMEIRO_DIGITO = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

    private static final int[] PESOS_SEGUNDO_DIGITO = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

    public static final int DIVISOR_DIGITO_VERIFICADOR = 11;
    
    public static final int RESTO_MAXIMO_DIGITO_ZERO = 1;
    
    public static final int DIGITO_ZERO = 0;

    public static final int VALOR_INICIAL_SOMA = 0;
    
    public static final int INDICE_INICIAL = 0;

    public static final int QUANTIDADE_DIGITOS_BASE_CNPJ = 12;
    
    public static final int QUANTIDADE_DIGITOS_COM_PRIMEIRO_VERIFICADOR = 13;

    public static final int INDICE_PRIMEIRO_DIGITO_VERIFICADOR = 12;
    
    public static final int INDICE_SEGUNDO_DIGITO_VERIFICADOR = 13;

    public static final String FORMATO_CNPJ = "(\\d{14}|\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2})";

    public static final String FORMATO_DIGITOS_IGUAIS = "(\\d)\\1{13}";

    public static final String FORMATO_CARACTERES_NAO_NUMERICOS = "[^0-9]";

    public static final String MENSAGEM_CNPJ_OBRIGATORIO =  "O CNPJ deve ser informado!";

    public static final String MENSAGEM_CNPJ_INVALIDO = "O CNPJ informado é inválido. Digite um CNPJ válido!";

    public static int[] getPesosPrimeiroDigito() {
        return PESOS_PRIMEIRO_DIGITO.clone();
    }

    public static int[] getPesosSegundoDigito() {
        return PESOS_SEGUNDO_DIGITO.clone();
    }
    
    private CnpjConstantes() {
    	
    }

}
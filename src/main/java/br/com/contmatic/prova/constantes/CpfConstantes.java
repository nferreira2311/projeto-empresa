package br.com.contmatic.prova.constantes;

public final class CpfConstantes {

    public static final int TAMANHO_CPF = 11;

    public static final int PESO_INICIAL_PRIMEIRO_DIGITO = 10;
    public static final int PESO_INICIAL_SEGUNDO_DIGITO = 11;

    public static final int DIVISOR_DIGITO_VERIFICADOR = 11;
    public static final int RESTO_MAXIMO_DIGITO_ZERO = 1;
    public static final int DIGITO_ZERO = 0;
    public static final int DIFERENCA_PESO = 1;

    public static final int QUANTIDADE_DIGITOS_VERIFICADORES = 2;
    public static final int QUANTIDADE_DIGITOS_BASE_CPF =
            TAMANHO_CPF - QUANTIDADE_DIGITOS_VERIFICADORES;
    public static final int QUANTIDADE_DIGITOS_PRIMEIRO_VERIFICADOR = 1;
    public static final int QUANTIDADE_DIGITOS_ANTES_SEGUNDO_VERIFICADOR =
            QUANTIDADE_DIGITOS_BASE_CPF + QUANTIDADE_DIGITOS_PRIMEIRO_VERIFICADOR;

    public static final int VALOR_INICIAL_SOMA = 0;
    public static final int INDICE_INICIAL = 0;

    public static final String FORMATO_CPF =
            "(\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})";

    public static final String FORMATO_DIGITOS_IGUAIS = "(\\d)\\1{10}";
    public static final String FORMATO_CARACTERES_NAO_NUMERICOS = "[^0-9]";

    public static final String MENSAGEM_CPF_OBRIGATORIO =
            "O CPF deve ser informado!";

    public static final String MENSAGEM_CPF_INVALIDO =
            "O CPF informado é inválido. Digite um CPF válido!";

    private CpfConstantes() {
    }
}
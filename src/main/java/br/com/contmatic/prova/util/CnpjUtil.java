package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.ValidacaoUtil.*;
import static java.lang.Character.getNumericValue;

public final class CnpjUtil {

	 private static final String CARACTERE_VAZIO = "";

	 private static final int[] PESOS_PRIMEIRO_DIGITO = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

	 private static final int[] PESOS_SEGUNDO_DIGITO = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

	 private static final int DIVISOR_DIGITO_VERIFICADOR = 11;
	    
	 private static final int RESTO_MAXIMO_DIGITO_ZERO = 1;
	    
	 private static final int DIGITO_ZERO = 0;

	 private static final int VALOR_INICIAL_SOMA = 0;
	    
	 private static final int INDICE_INICIAL = 0;

	 private static final int QUANTIDADE_DIGITOS_BASE_CNPJ = 12;
	    
	 private static final int QUANTIDADE_DIGITOS_COM_PRIMEIRO_VERIFICADOR = 13;

	 private static final int INDICE_PRIMEIRO_DIGITO_VERIFICADOR = 12;
	    
	 private static final int INDICE_SEGUNDO_DIGITO_VERIFICADOR = 13;

	 private static final String FORMATO_CNPJ = "(\\d{14}|\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2})";

	 private static final String FORMATO_DIGITOS_IGUAIS = "(\\d)\\1{13}";

	 private static final String FORMATO_CARACTERES_NAO_NUMERICOS = "[\\D]"; 

	 private static final String MENSAGEM_CNPJ_INVALIDO = "O CNPJ informado é inválido. Digite um CNPJ válido!";
	
	private CnpjUtil() {
	}
	
	public static void validateCnpj(String cnpj) {
	    isNotNull(cnpj, "cnpj");
	    isNotBlank(cnpj, "cnpj");
	    if (!hasValidFormat(cnpj)) {
	        throw new IllegalArgumentException(MENSAGEM_CNPJ_INVALIDO);
	    }
	    String cnpjLimpo = removeFormatting(cnpj);
	    if (hasAllIdenticalDigits(cnpjLimpo)) {
	        throw new IllegalArgumentException(MENSAGEM_CNPJ_INVALIDO);
	    }
	    if (!checkVerificationDigits(cnpjLimpo)) {
	        throw new IllegalArgumentException(MENSAGEM_CNPJ_INVALIDO);
	    }
	}

	private static boolean checkVerificationDigits(String cnpj) {
	    int primeiroDigito = calculateFirstDigit(cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_BASE_CNPJ));
	    int segundoDigito = calculateSecondDigit(cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_COM_PRIMEIRO_VERIFICADOR));
	    int primeiroDigitoInformado = getNumericValue(cnpj.charAt(INDICE_PRIMEIRO_DIGITO_VERIFICADOR));
	    int segundoDigitoInformado = getNumericValue(cnpj.charAt(INDICE_SEGUNDO_DIGITO_VERIFICADOR));
	    return primeiroDigito == primeiroDigitoInformado && segundoDigito == segundoDigitoInformado;
	}
	
	private static String removeFormatting(String cnpj) {
		return cnpj.replaceAll(FORMATO_CARACTERES_NAO_NUMERICOS, CARACTERE_VAZIO);
	}
	
	private static boolean hasValidFormat(String cnpj) {
	    return cnpj.matches(FORMATO_CNPJ);
	}
	
	private static boolean hasAllIdenticalDigits(String cnpj) {
	    return cnpj.matches(FORMATO_DIGITOS_IGUAIS); 
	}

	private static int calculateFirstDigit(String cnpj) {
	    return calculateVerificationDigit(cnpj, PESOS_PRIMEIRO_DIGITO);
	}
	
	private static int calculateSecondDigit(String cnpj) {
	    return calculateVerificationDigit(cnpj, PESOS_SEGUNDO_DIGITO);
	}
	
	private static int calculateVerificationDigit(String cnpj, int[] pesos) {
	    int soma = VALOR_INICIAL_SOMA;
	    for (int indice = INDICE_INICIAL; indice < pesos.length; indice++) {
	        int numero = getNumericValue(cnpj.charAt(indice));
	        soma = soma + (numero * pesos[indice]);
	    }
	    int resto = soma % DIVISOR_DIGITO_VERIFICADOR;
	    if (resto <= RESTO_MAXIMO_DIGITO_ZERO) {
	        return DIGITO_ZERO;
	    }
	    return DIVISOR_DIGITO_VERIFICADOR - resto;
	}

}
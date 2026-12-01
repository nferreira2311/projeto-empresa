package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.CnpjConstantes.*;
import static br.com.contmatic.prova.util.ValidacaoUtil.*;

public final class CnpjUtil {
	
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
	    int primeiroDigitoInformado = Character.getNumericValue(cnpj.charAt(INDICE_PRIMEIRO_DIGITO_VERIFICADOR));
	    int segundoDigitoInformado = Character.getNumericValue(cnpj.charAt(INDICE_SEGUNDO_DIGITO_VERIFICADOR));
	    return primeiroDigito == primeiroDigitoInformado && segundoDigito == segundoDigitoInformado;
	}
	
	private static String removeFormatting(String cnpj) {
		return cnpj.replaceAll(FORMATO_CARACTERES_NAO_NUMERICOS, ""); 
	}
	
	private static boolean hasValidFormat(String cnpj) {
	    return cnpj.matches(FORMATO_CNPJ);
	}
	
	private static boolean hasAllIdenticalDigits(String cnpj) {
	    return cnpj.matches(FORMATO_DIGITOS_IGUAIS); 
	}

	private static int calculateFirstDigit(String cnpj) {
	    return calculateVerificationDigit(cnpj, getPesosPrimeiroDigito());
	}
	
	private static int calculateSecondDigit(String cnpj) {
	    return calculateVerificationDigit(cnpj, getPesosSegundoDigito());
	}
	
	private static int calculateVerificationDigit(String cnpj, int[] pesos) {
	    int soma = VALOR_INICIAL_SOMA;
	    for (int indice = INDICE_INICIAL; indice < pesos.length; indice++) {
	        int numero = Character.getNumericValue(cnpj.charAt(indice));
	        soma = soma + (numero * pesos[indice]);
	    }
	    int resto = soma % DIVISOR_DIGITO_VERIFICADOR;
	    if (resto <= RESTO_MAXIMO_DIGITO_ZERO) {
	        return DIGITO_ZERO;
	    }
	    return DIVISOR_DIGITO_VERIFICADOR - resto;
	}

}
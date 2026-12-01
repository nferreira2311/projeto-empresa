package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.CpfConstantes.*;
import static br.com.contmatic.prova.util.ValidacaoUtil.*;


public final class CpfUtil {
	                                          
	private CpfUtil() {

	}

	public static void validateCpf(String cpf) {
		isNotNull(cpf, "cpf");
		isNotBlank(cpf, "cpf");
		if (!hasValidFormat(cpf)) {
		    throw new IllegalArgumentException(MENSAGEM_CPF_INVALIDO);
		}
		String cpfLimpo = removeFormatting(cpf);
		if (hasAllIdenticalDigits(cpfLimpo)) {
			throw new IllegalArgumentException(MENSAGEM_CPF_INVALIDO);
		}
		if (!firstDigitMatches(cpfLimpo)) {
			throw new IllegalArgumentException(MENSAGEM_CPF_INVALIDO);
		}
		if (!secondDigitMatches(cpfLimpo)) {
			throw new IllegalArgumentException(MENSAGEM_CPF_INVALIDO);
		}
	}
	
	private static boolean hasAllIdenticalDigits(String cpf) {
		return cpf.matches(FORMATO_DIGITOS_IGUAIS);
	}
	
	private static String removeFormatting(String cpf) {
		return cpf.replaceAll(FORMATO_CARACTERES_NAO_NUMERICOS, "");
	}
	
	private static int calculateFirstDigit(String cpf) {
	    return calculateVerificationDigit(cpf, PESO_INICIAL_PRIMEIRO_DIGITO);
	}
	
	private static int calcularSomaPonderada(String cpf, int pesoInicial) {
		int peso = pesoInicial;
		int soma = VALOR_INICIAL_SOMA;
		for (int indice = INDICE_INICIAL; indice < cpf.length(); indice++) {
			int numero = Character.getNumericValue(cpf.charAt(indice));
			soma += numero * peso;
			peso = peso - DIFERENCA_PESO;
		}
		return soma;
	}
	
	private static int calculateSecondDigit(String cpf) {
	    return calculateVerificationDigit(cpf, PESO_INICIAL_SEGUNDO_DIGITO);
	}
	
	private static boolean firstDigitMatches(String cpf) {
		int quantidadeDigitosBase = QUANTIDADE_DIGITOS_BASE_CPF;
		String cpfBase = cpf.substring(INDICE_INICIAL, quantidadeDigitosBase);
		int primeiroDigitoCalculado = calculateFirstDigit(cpfBase);
		
		int primeiroDigitoInformado = Character.getNumericValue(cpf.charAt(quantidadeDigitosBase));
	    return primeiroDigitoCalculado == primeiroDigitoInformado;
	}
	
	private static boolean secondDigitMatches(String cpf) {
	    int quantidadeDigitosBase = QUANTIDADE_DIGITOS_ANTES_SEGUNDO_VERIFICADOR;
	    String cpfBase = cpf.substring(INDICE_INICIAL, quantidadeDigitosBase);

	    int segundoDigitoCalculado = calculateSecondDigit(cpfBase);

	    int segundoDigitoInformado = Character.getNumericValue(
	            cpf.charAt(quantidadeDigitosBase));

	    return segundoDigitoCalculado == segundoDigitoInformado;
	}
	
	private static int calculateVerificationDigit(String cpf, int pesoInicial) {
	    int soma = calcularSomaPonderada(cpf, pesoInicial);
	    int resto = soma % DIVISOR_DIGITO_VERIFICADOR;

	    if (resto <= RESTO_MAXIMO_DIGITO_ZERO) {
	        return DIGITO_ZERO;
	    }

	    return DIVISOR_DIGITO_VERIFICADOR - resto;
	}
	
	private static boolean hasValidFormat(String cpf) {
	    return cpf.matches(FORMATO_CPF);
	}

}
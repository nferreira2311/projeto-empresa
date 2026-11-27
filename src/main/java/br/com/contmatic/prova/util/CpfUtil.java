package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.CpfConstantes.*;


public final class CpfUtil {
	                                          
	private CpfUtil() {

	}

	public static boolean isCpfValido(String cpf) {
		if (cpfNaoInformado(cpf)) {
		    return false;
		}
		if (temFormatoValido(cpf) == false) {
		    return false;
		}
		String cpfLimpo = removerFormatacao(cpf);
		if (possuiTodosOsDigitosIguais(cpfLimpo)) {
			return false;
		}
		if (primeiroDigitoConfere(cpfLimpo) == false) {
			return false;
		}
		return segundoDigitoConfere(cpfLimpo);
	}
	
	private static boolean possuiTodosOsDigitosIguais(String cpf) {
		return cpf.matches(FORMATO_DIGITOS_IGUAIS);
	}
	
	private static String removerFormatacao(String cpf) {
		return cpf.replaceAll(FORMATO_CARACTERES_NAO_NUMERICOS, "");
	}
	
	private static int calcularPrimeiroDigito(String cpf) {
	    return calcularDigitoVerificador(cpf, PESO_INICIAL_PRIMEIRO_DIGITO);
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
	
	private static int calcularSegundoDigito(String cpf) {
	    return calcularDigitoVerificador(cpf, PESO_INICIAL_SEGUNDO_DIGITO);
	}
	
	private static boolean primeiroDigitoConfere(String cpf) {
		int quantidadeDigitosBase = QUANTIDADE_DIGITOS_BASE_CPF;
		String cpfBase = cpf.substring(INDICE_INICIAL, quantidadeDigitosBase);
		int primeiroDigitoCalculado = calcularPrimeiroDigito(cpfBase);
		
		int primeiroDigitoInformado = Character.getNumericValue(cpf.charAt(quantidadeDigitosBase));
	    return primeiroDigitoCalculado == primeiroDigitoInformado;
	}
	
	private static boolean segundoDigitoConfere(String cpf) {
	    int quantidadeDigitosBase = QUANTIDADE_DIGITOS_ANTES_SEGUNDO_VERIFICADOR;
	    String cpfBase = cpf.substring(INDICE_INICIAL, quantidadeDigitosBase);

	    int segundoDigitoCalculado = calcularSegundoDigito(cpfBase);

	    int segundoDigitoInformado = Character.getNumericValue(
	            cpf.charAt(quantidadeDigitosBase));

	    return segundoDigitoCalculado == segundoDigitoInformado;
	}
	
	private static int calcularDigitoVerificador(String cpf, int pesoInicial) {
	    int soma = calcularSomaPonderada(cpf, pesoInicial);
	    int resto = soma % DIVISOR_DIGITO_VERIFICADOR;

	    if (resto <= RESTO_MAXIMO_DIGITO_ZERO) {
	        return DIGITO_ZERO;
	    }

	    return DIVISOR_DIGITO_VERIFICADOR - resto;
	}
	
	private static boolean temFormatoValido(String cpf) {
	    return cpf.matches(FORMATO_CPF);
	}

	public static String getMensagemValidacaoCpf(String cpf) {
		if (cpfNaoInformado(cpf)) {
	        return MENSAGEM_CPF_OBRIGATORIO;
	    }
		if (isCpfValido(cpf) == false) {
			return MENSAGEM_CPF_INVALIDO;
		}
		return "";
	}
	
	private static boolean cpfNaoInformado(String cpf) {
		return ValidacaoUtil.isTextoInformado(cpf) == false;
	}

}
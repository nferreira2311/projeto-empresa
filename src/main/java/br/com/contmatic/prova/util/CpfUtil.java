package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.CpfConstantes.MENSAGEM_CPF_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.CpfConstantes.MENSAGEM_CPF_INVALIDO;

public final class CpfUtil {

	// depois voltar aqui e adicionar com mensagem o resultado de cada uma
	
	private static final int TAMANHO_CPF = 11;
	
	private static final int PESO_INICIAL_PRIMEIRO_DIGITO = 10;
	
	private static final int DIVISOR_DIGITO_VERIFICADOR = 11;
	
	private static final int RESTO_MAXIMO_DIGITO_ZERO = 1;
	
	private static final int DIGITO_ZERO = 0;
	
	private static final int DIFERENCA_PESO = 1;
	
	private static final int PESO_INICIAL_SEGUNDO_DIGITO = 11;
	
	private static final int QUANTIDADE_DIGITOS_VERIFICADORES = 2;
	
	private static final int QUANTIDADE_DIGITOS_BASE_CPF =
	        TAMANHO_CPF - QUANTIDADE_DIGITOS_VERIFICADORES;
	
	private static final int QUANTIDADE_DIGITOS_PRIMEIRO_VERIFICADOR = 1;
	
	private static final int QUANTIDADE_DIGITOS_ANTES_SEGUNDO_VERIFICADOR =
	        QUANTIDADE_DIGITOS_BASE_CPF + QUANTIDADE_DIGITOS_PRIMEIRO_VERIFICADOR;
	
	
	private static final int VALOR_INICIAL_SOMA = 0;
	
	private static final int INDICE_INICIAL = 0;
	
	private static final String FORMATO_CPF = "(\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})";
	                                          
	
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
		return cpf.matches("(\\d)\\1{10}");
	}
	
	private static String removerFormatacao(String cpf) {
		return cpf.replaceAll("[^0-9]", "");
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
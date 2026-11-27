package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constantes.EmpresaConstantes;

import static br.com.contmatic.prova.constantes.CnpjConstantes.MENSAGEM_CNPJ_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.CnpjConstantes.MENSAGEM_CNPJ_INVALIDO;

public final class CnpjUtil {
	
	private static final String FORMATO_CNPJ = "(\\d{14}|\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2})";
            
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
	
	
	private CnpjUtil() {
		
	}
	
	public static boolean isCnpjValido(String cnpj) {
		if (cnpjNaoInformado(cnpj)) {
		    return false;
		}
		String cnpjLimpo = removerFormatacao(cnpj);
		if (cnpjLimpo.length() != EmpresaConstantes.TAMANHO_CNPJ) {
			return false;
		}
		if (!temFormatoValido(cnpj)) {
		    return false;
		}
		if (possuiTodosOsDigitosIguais(cnpjLimpo)) {
		    return false;
		}
		return digitosVerificadoresConferem(cnpjLimpo);
	}
	
	public static String getMensagemValidacaoCnpj(String cnpj) {
		if (cnpjNaoInformado(cnpj)) {
		    return MENSAGEM_CNPJ_OBRIGATORIO;
		}
	    if (isCnpjValido(cnpj) == false) {
	        return MENSAGEM_CNPJ_INVALIDO;
	    }
	    return "";
	}
	
	private static boolean digitosVerificadoresConferem(String cnpj) {

	    int primeiroDigito = calcularPrimeiroDigito(
	            cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_BASE_CNPJ));

	    int segundoDigito = calcularSegundoDigito(
	            cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_COM_PRIMEIRO_VERIFICADOR));

	    int primeiroDigitoInformado = Character.getNumericValue(
	            cnpj.charAt(INDICE_PRIMEIRO_DIGITO_VERIFICADOR));

	    int segundoDigitoInformado = Character.getNumericValue(
	            cnpj.charAt(INDICE_SEGUNDO_DIGITO_VERIFICADOR));

	    return primeiroDigito == primeiroDigitoInformado
	            && segundoDigito == segundoDigitoInformado;
	}
	
	private static String removerFormatacao(String cnpj) {
		return cnpj.replaceAll("[^0-9]", ""); 
	}
	
	private static boolean temFormatoValido(String cnpj) {
	    return cnpj.matches(FORMATO_CNPJ);
	}
	
	private static boolean possuiTodosOsDigitosIguais(String cnpj) {
	    return cnpj.matches("(\\d)\\1{13}"); // sequencia de números iguais
	}
	
	private static boolean cnpjNaoInformado(String cnpj) {
		return ValidacaoUtil.isTextoInformado(cnpj) == false;
	}
	
	private static int calcularPrimeiroDigito(String cnpj) {
	    return calcularDigitoVerificador(cnpj, PESOS_PRIMEIRO_DIGITO);
	}
	
	private static int calcularSegundoDigito(String cnpj) {
	    return calcularDigitoVerificador(cnpj, PESOS_SEGUNDO_DIGITO);
	}
	
	private static int calcularDigitoVerificador(String cnpj, int[] pesos) {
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
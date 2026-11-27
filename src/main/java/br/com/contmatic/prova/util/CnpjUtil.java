package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.CnpjConstantes.*;
import br.com.contmatic.prova.constantes.CnpjConstantes;

public final class CnpjUtil {
	
	private CnpjUtil() {
		
	}
	
	public static boolean isCnpjValido(String cnpj) {
		if (cnpjNaoInformado(cnpj)) {
		    return false;
		}
		String cnpjLimpo = removerFormatacao(cnpj);
		if (cnpjLimpo.length() != TAMANHO_CNPJ) {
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
	    int primeiroDigito = calcularPrimeiroDigito(cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_BASE_CNPJ));
	    int segundoDigito = calcularSegundoDigito(cnpj.substring(INDICE_INICIAL, QUANTIDADE_DIGITOS_COM_PRIMEIRO_VERIFICADOR));
	    int primeiroDigitoInformado = Character.getNumericValue(cnpj.charAt(INDICE_PRIMEIRO_DIGITO_VERIFICADOR));
	    int segundoDigitoInformado = Character.getNumericValue(cnpj.charAt(INDICE_SEGUNDO_DIGITO_VERIFICADOR));
	    return primeiroDigito == primeiroDigitoInformado && segundoDigito == segundoDigitoInformado;
	}
	
	private static String removerFormatacao(String cnpj) {
		return cnpj.replaceAll(FORMATO_CARACTERES_NAO_NUMERICOS, ""); 
	}
	
	private static boolean temFormatoValido(String cnpj) {
	    return cnpj.matches(FORMATO_CNPJ);
	}
	
	private static boolean possuiTodosOsDigitosIguais(String cnpj) {
	    return cnpj.matches(FORMATO_DIGITOS_IGUAIS); 
	}
	
	private static boolean cnpjNaoInformado(String cnpj) {
		return ValidacaoUtil.isTextoInformado(cnpj) == false;
	}
	
	private static int calcularPrimeiroDigito(String cnpj) {
	    return calcularDigitoVerificador(cnpj, CnpjConstantes.getPesosPrimeiroDigito());
	}
	
	private static int calcularSegundoDigito(String cnpj) {
	    return calcularDigitoVerificador(cnpj, CnpjConstantes.getPesosSegundoDigito());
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
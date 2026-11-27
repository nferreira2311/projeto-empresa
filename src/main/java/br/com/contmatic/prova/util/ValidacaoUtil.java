package br.com.contmatic.prova.util;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class ValidacaoUtil {
	
	private ValidacaoUtil() {

	}
	
	public static boolean isTextoInformado(String texto) {
	    return texto != null && !texto.isBlank();
	}
	
	public static boolean isNumeroPositivo(BigDecimal numero) {
	    return numero != null && numero.signum() > 0;
	}

	public static boolean isNumeroPositivo(Integer numero) {
	    return numero != null && numero > 0; // nao aceita zero
	}
	
	public static boolean isNumeroNaoNegativo(BigDecimal numero) {
		return numero != null && numero.signum() >= 0;
	}
	public static boolean isNumeroNaoNegativo(Integer numero) {
		return numero != null && numero >= 0; // aceita zero
	}

	public static boolean isDataInformada(LocalDate data) {
	    return data != null;
	}
	
	public static boolean isBooleanInformado(Boolean valor) {
	    return valor != null;
	}
	
	public static boolean temTamanhoValido(String texto, int tamanhoMinimo, int tamanhoMaximo) {
	    return isTextoInformado(texto) && texto.length() >= tamanhoMinimo
	    		                                            && texto.length() <= tamanhoMaximo;
	}

	
	
	
	
	
}
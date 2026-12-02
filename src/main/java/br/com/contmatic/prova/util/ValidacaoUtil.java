package br.com.contmatic.prova.util;

import java.math.BigDecimal;
import java.util.Collection;

import static br.com.contmatic.prova.constantes.ValidacaoConstantes.*;

public final class ValidacaoUtil {
	
	private ValidacaoUtil() {

	}
	
	public static void isNotNull(Object object, String campo) {
		if (object == null) {
			throw new IllegalArgumentException(String.format(CAMPO_NAO_PODE_SER_NULO, campo));
		}
	}
	
	public static void isNotBlank(String texto, String campo) {
		isNotNull(texto, campo);
		if (texto.isBlank()) {
			throw new IllegalArgumentException(String.format(CAMPO_NAO_PODE_SER_VAZIO, campo));
		}
	}

	public static void isPositive(BigDecimal numero, String campo) {
		isNotNull(numero, campo);
		if (numero.signum() <= 0) {
			throw new IllegalArgumentException(String.format(CAMPO_DEVE_SER_POSITIVO, campo));
		}
	}
	
	public static void isPositive(Integer numero, String campo) {
        isNotNull(numero, campo);
        if (numero <= 0) {
            throw new IllegalArgumentException(String.format(CAMPO_DEVE_SER_POSITIVO, campo));
        }
    }

	public static void isNonNegative(BigDecimal numero, String campo) {
		isNotNull(numero, campo);
		if (numero.signum() < 0) {
			throw new IllegalArgumentException(String.format(CAMPO_NAO_PODE_SER_NEGATIVO, campo));		
		}
	}
	
	public static void isNonNegative(Integer numero, String campo) {
		isNotNull(numero, campo);
        if (numero < 0) {
            throw new IllegalArgumentException(String.format(CAMPO_NAO_PODE_SER_NEGATIVO, campo));
        }
    }
	
	public static void isNotEmpty(Collection<?> collection, String campo) {
	    isNotNull(collection, campo);
	    if (collection.isEmpty()) {
	        throw new IllegalArgumentException(String.format(CAMPO_NAO_PODE_SER_VAZIO, campo));
	    }
	}
	
	public static void hasValidLength(String texto, int tamanhoMinimo, int tamanhoMaximo, String campo) {
        if (texto != null && (texto.length() < tamanhoMinimo || texto.length() > tamanhoMaximo)) {
            throw new IllegalArgumentException(String.format(CAMPO_TAMANHO_INVALIDO, campo, tamanhoMinimo, tamanhoMaximo));
        }
    }
	
	public static void isRegexValid(String texto, String regex, String campo) {
		if (texto != null && !texto.matches(regex)) {
			throw new IllegalArgumentException(String.format(CAMPO_FORMATO_INVALIDO, campo));
		}
	}

}
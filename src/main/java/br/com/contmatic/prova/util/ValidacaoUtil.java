package br.com.contmatic.prova.util;

import static java.lang.String.format;

import java.math.BigDecimal;
import java.util.Collection;
import java.time.LocalDate;
import java.time.ZoneId;

public final class ValidacaoUtil {
	
	private static final String CAMPO_NAO_PODE_SER_NULO = "O campo %s não pode ser nulo";

    private static final String CAMPO_NAO_PODE_SER_VAZIO = "O campo %s não pode ser vazio";

    private static final String CAMPO_DEVE_SER_POSITIVO = "O campo %s deve ser maior que zero";

    private static final String CAMPO_NAO_PODE_SER_NEGATIVO = "O campo %s não pode ser negativo";

    private static final String CAMPO_TAMANHO_INVALIDO = "O campo %s deve ter entre %d e %d caracteres";

    private static final String CAMPO_FORMATO_INVALIDO = "O campo %s é inválido";
	
    private static final String DATA_DEVE_SER_ATUAL = "A data de %s deve ser a data atual";
    
	private ValidacaoUtil() {
	}
	
	public static void isNotNull(Object object, String campo) {
		if (object == null) {
			throw new IllegalArgumentException(format(CAMPO_NAO_PODE_SER_NULO, campo));
		}
	}
	
	public static void isNotBlank(String texto, String campo) {
		isNotNull(texto, campo);
		if (texto.isBlank()) {
			throw new IllegalArgumentException(format(CAMPO_NAO_PODE_SER_VAZIO, campo));
		}
	}

	public static void isPositive(BigDecimal numero, String campo) {
		isNotNull(numero, campo);
		if (numero.signum() <= 0) {
			throw new IllegalArgumentException(format(CAMPO_DEVE_SER_POSITIVO, campo));
		}
	}
	
	public static void isPositive(Integer numero, String campo) {
        isNotNull(numero, campo);
        if (numero <= 0) {
            throw new IllegalArgumentException(format(CAMPO_DEVE_SER_POSITIVO, campo));
        }
    }

	public static void isNonNegative(BigDecimal numero, String campo) {
		isNotNull(numero, campo);
		if (numero.signum() < 0) {
			throw new IllegalArgumentException(format(CAMPO_NAO_PODE_SER_NEGATIVO, campo));		
		}
	}
	
	public static void isNonNegative(Integer numero, String campo) {
		isNotNull(numero, campo);
        if (numero < 0) {
            throw new IllegalArgumentException(format(CAMPO_NAO_PODE_SER_NEGATIVO, campo));
        }
    }
	
	public static void isNotEmpty(Collection<?> collection, String campo) {
	    isNotNull(collection, campo);
	    if (collection.isEmpty()) {
	        throw new IllegalArgumentException(format(CAMPO_NAO_PODE_SER_VAZIO, campo));
	    }
	}
	
	public static void hasValidLength(String texto, int tamanhoMinimo, int tamanhoMaximo, String campo) {
        if (texto != null && (texto.length() < tamanhoMinimo || texto.length() > tamanhoMaximo)) {
            throw new IllegalArgumentException(format(CAMPO_TAMANHO_INVALIDO, campo, tamanhoMinimo, tamanhoMaximo));
        }
    }
	
	public static void isRegexValid(String texto, String regex, String campo) {
		if (texto != null && !texto.matches(regex)) {
			throw new IllegalArgumentException(format(CAMPO_FORMATO_INVALIDO, campo));
		}
	}
	
	public static void isDateToday(LocalDate date, String campo) {
	    isNotNull(date, campo);
	    if (!date.isEqual(LocalDate.now(ZoneId.systemDefault()))) {
	        throw new IllegalArgumentException(format(DATA_DEVE_SER_ATUAL, campo));
	    }
	}

}
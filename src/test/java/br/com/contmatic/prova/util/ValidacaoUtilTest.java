package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.ValidacaoUtil.*;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ValidacaoUtilTest {
	
	
	@Test
	void nao_deve_lancar_excecao_quando_objeto_nao_for_nulo() {
	    assertDoesNotThrow(() -> isNotNull("Contmatic", "nome"));
	}
	
	@Test
	void deve_lancar_excecao_quando_objeto_for_nulo() {
	    assertThrows(IllegalArgumentException.class, () -> isNotNull(null, "nome"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_texto_nao_for_vazio() {
	    assertDoesNotThrow(() -> isNotBlank("Contmatic", "nome"));
	}
	
	@Test
	void deve_lancar_excecao_quando_texto_for_vazio() {
	    assertThrows(IllegalArgumentException.class, () -> isNotBlank("   ", "nome"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_big_decimal_for_positivo() {
	    assertDoesNotThrow(() -> isPositive(new BigDecimal("10.50"), "capitalSocial"));
	}
	
	@Test
	void deve_lancar_excecao_quando_big_decimal_for_zero() {
	    assertThrows(IllegalArgumentException.class, () -> isPositive(BigDecimal.ZERO, "capitalSocial"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_integer_for_positivo() {
	    assertDoesNotThrow(() -> isPositive(10, "numero"));
	}
	
	@Test
	void deve_lancar_excecao_quando_integer_for_zero() {
	    assertThrows(IllegalArgumentException.class, () -> isPositive(0, "numero"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_big_decimal_for_zero() {
	    assertDoesNotThrow(() -> isNonNegative(BigDecimal.ZERO, "capitalSocial"));
	}
	
	@Test
	void deve_lancar_excecao_quando_big_decimal_for_negativo() {
	    assertThrows(IllegalArgumentException.class, () -> isNonNegative(new BigDecimal("-10.50"), "capitalSocial"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_integer_for_zero() {
	    assertDoesNotThrow(() -> isNonNegative(0, "numero"));
	}
	
	@Test
	void deve_lancar_excecao_quando_integer_for_negativo() {
	    assertThrows(IllegalArgumentException.class, () -> isNonNegative(-1, "numero"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_texto_tiver_tamanho_valido() {
	    assertDoesNotThrow(() -> hasValidLength("Contmatic", 2, 100, "nome"));
	}
	
	@Test
	void deve_lancar_excecao_quando_texto_for_menor_que_tamanho_minimo() {
	    assertThrows(IllegalArgumentException.class, () -> hasValidLength("A", 2, 100, "nome"));
	}
	
	@Test
	void deve_lancar_excecao_quando_texto_for_maior_que_tamanho_maximo() {
	    assertThrows(IllegalArgumentException.class, () -> hasValidLength("Contmatic", 2, 5, "nome"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_texto_for_nulo() {
	    assertDoesNotThrow(() -> hasValidLength(null, 2, 100, "nome"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_texto_corresponder_a_regex() {
	    assertDoesNotThrow(() -> isRegexValid("12345", "\\d{5}", "cep"));
	}
	
	@Test
	void deve_lancar_excecao_quando_texto_nao_corresponder_a_regex() {
	    assertThrows(IllegalArgumentException.class, () -> isRegexValid("1234A", "\\d{5}", "cep"));
	}
	
	@Test
	void nao_deve_lancar_excecao_quando_texto_for_nulo_na_validacao_regex() {
	    assertDoesNotThrow(() -> isRegexValid(null, "\\d{5}", "cep"));
	}

}
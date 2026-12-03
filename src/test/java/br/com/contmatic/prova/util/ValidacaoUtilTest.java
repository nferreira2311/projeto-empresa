package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.ValidacaoUtil.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

import java.math.BigDecimal;
import java.time.LocalDate;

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
    void deve_lancar_excecao_com_mensagem_quando_objeto_for_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class,() -> isNotNull(null, "nome"));
        assertThat(excecao.getMessage(), containsString("nome"));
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
    void deve_lancar_excecao_quando_texto_for_nulo() {
        assertThrows(IllegalArgumentException.class,() -> isNotBlank(null, "nome"));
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
    	BigDecimal valor = new BigDecimal (-10.50);
        assertThrows(IllegalArgumentException.class, () -> isNonNegative(valor, "capitalSocial"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_integer_for_zero() {
        assertDoesNotThrow(() -> isNonNegative(0, "numero"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_integer_for_positivo_na_validacao_nao_negativa() {
        assertDoesNotThrow(() -> isNonNegative(10, "numero"));
    }

    @Test
    void deve_lancar_excecao_quando_integer_for_negativo() {
        assertThrows(IllegalArgumentException.class, () -> isNonNegative(-1, "numero"));
    }

    @Test
    void deve_lancar_excecao_quando_integer_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> isNonNegative((Integer) null, "numero"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_texto_tiver_tamanho_valido() {
        assertDoesNotThrow(() -> hasValidLength("Contmatic", 2, 100, "nome"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_texto_tiver_tamanho_minimo() {
        assertDoesNotThrow(() -> hasValidLength("AB", 2, 100, "nome"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_texto_tiver_tamanho_maximo() {
        assertDoesNotThrow(() -> hasValidLength("A".repeat(100), 2, 100, "nome"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_texto_for_nulo() {
        assertDoesNotThrow(() -> hasValidLength(null, 2, 100, "nome"));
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
    void nao_deve_lancar_excecao_quando_texto_corresponder_a_regex() {
        assertDoesNotThrow(() -> isRegexValid("12345", "\\d{5}", "cep"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_texto_for_nulo_na_validacao_regex() {
        assertDoesNotThrow(() -> isRegexValid(null, "\\d{5}", "cep"));
    }

    @Test
    void deve_lancar_excecao_quando_texto_nao_corresponder_a_regex() {
        assertThrows(IllegalArgumentException.class, () -> isRegexValid("1234A", "\\d{5}", "cep"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_lista_tiver_elementos() {
        assertDoesNotThrow(() -> isNotEmpty(java.util.List.of("A", "B"), "nomes"));
    }

    @Test
    void deve_lancar_excecao_quando_lista_for_vazia() {
        assertThrows(IllegalArgumentException.class, () -> isNotEmpty(java.util.Collections.emptyList(), "nomes"));
    }

    @Test
    void deve_lancar_excecao_quando_lista_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> isNotEmpty(null, "nomes"));
    }

    @Test
    void nao_deve_lancar_excecao_quando_data_for_atual() {
        assertDoesNotThrow(() -> isDateToday(LocalDate.now(), "dataAbertura"));
    }

    @Test
    void deve_lancar_excecao_quando_data_for_anterior() {
        LocalDate hoje = LocalDate.now();
        LocalDate ontem = hoje.minusDays(1);
        assertThrows(IllegalArgumentException.class, () -> isDateToday(ontem, "dataAbertura"));
    }

    @Test
    void deve_lancar_excecao_quando_data_for_futura() {
        LocalDate hoje = LocalDate.now();
        LocalDate amanha = hoje.plusDays(1);
        assertThrows(IllegalArgumentException.class, () -> isDateToday(amanha, "dataAbertura"));
    }

    @Test
    void deve_lancar_excecao_quando_data_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> isDateToday(null, "dataAbertura"));
    }

}
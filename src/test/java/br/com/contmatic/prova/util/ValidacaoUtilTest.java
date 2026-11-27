package br.com.contmatic.prova.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class ValidacaoUtilTest {

	@Test
	public void deve_retornar_true_para_big_decimal_positivo() {
	    BigDecimal numero = new BigDecimal("10.50");
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(true));
	}

	@Test
	public void deve_retornar_true_para_big_decimal_zero() {
	    BigDecimal numero = BigDecimal.ZERO;
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(false));
	}

	@Test
	public void deve_retornar_true_para_big_decimal_negativo() {
	    BigDecimal numero = new BigDecimal("-10.50");
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(false));
	}

	@Test
	public void deve_retornar_true_para_big_decimal_nulo() {
	    assertThat(ValidacaoUtil.isNumeroPositivo((BigDecimal)null), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_integer_positivo() {
	    Integer numero = 10;
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(true));
	}

	@Test
	public void deve_retornar_false_para_integer_zero() {
	    Integer numero = 0;
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(false));
	}

	@Test
	public void deve_retornar_false_para_integer_negativo() {
	    Integer numero = -10;
	    assertThat(ValidacaoUtil.isNumeroPositivo(numero), is(false));
	}

	@Test
	public void deve_retornar_false_para_integer_nulo() {
	    assertThat(ValidacaoUtil.isNumeroPositivo((Integer) null), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_big_decimal_nao_negativo() {
	    BigDecimal numero = new BigDecimal("10.50");
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(true));
	}

	@Test
	public void nao_deve_retornar_false_para_big_decimal_zero() {
	    BigDecimal numero = BigDecimal.ZERO;
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(true));
	}

	@Test
	public void nao_deve_retornar_true_para_big_decimal_negativo() {
	    BigDecimal numero = new BigDecimal("-10.50");

	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(false));
	}

	@Test
	public void nao_deve_retornar_true_para_big_decimal_nulo() {
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo((BigDecimal) null), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_data_informada() {
	    LocalDate data = LocalDate.of(2026, 11, 27);

	    assertThat(ValidacaoUtil.isDataInformada(data), is(true));
	}

	@Test
	public void deve_retornar_false_para_data_nula() {
	    assertThat(ValidacaoUtil.isDataInformada(null), is(false));
	}

	@Test
	public void deve_retornar_true_para_boolean_true() {
	    assertThat(ValidacaoUtil.isBooleanInformado(true), is(true));
	}

	@Test
	public void deve_retornar_true_para_boolean_false() {
	    assertThat(ValidacaoUtil.isBooleanInformado(false), is(true));
	}

	@Test
	public void deve_retornar_false_para_boolean_nulo() {
	    assertThat(ValidacaoUtil.isBooleanInformado(null), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_integer_nao_negativo() {
	    Integer numero = 10;
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(true));
	}

	@Test
	public void deve_retornar_true_para_integer_zero_nao_negativo() {
	    Integer numero = 0;
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(true));
	}

	@Test
	public void deve_retornar_false_para_integer_negativo_nao_negativo() {
	    Integer numero = -10;
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo(numero), is(false));
	}

	@Test
	public void deve_retornar_false_para_integer_nulo_nao_negativo() {
	    assertThat(ValidacaoUtil.isNumeroNaoNegativo((Integer) null), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_texto_informado() {
	    assertThat(ValidacaoUtil.isTextoInformado("Contmatic"), is(true));
	}

	@Test
	public void deve_retornar_false_para_texto_nulo() {
	    assertThat(ValidacaoUtil.isTextoInformado(null), is(false));
	}

	@Test
	public void deve_retornar_false_para_texto_vazio() {
	    assertThat(ValidacaoUtil.isTextoInformado(""), is(false));
	}

	@Test
	public void deve_retornar_false_para_texto_com_espacos() {
	    assertThat(ValidacaoUtil.isTextoInformado("   "), is(false));
	}
	
	@Test
	public void deve_retornar_true_para_texto_no_tamanho_minimo() {
	    assertThat(ValidacaoUtil.temTamanhoValido("AB", 2, 10), is(true));
	}

	@Test
	public void deve_retornar_true_para_texto_no_tamanho_maximo() {
	    assertThat(ValidacaoUtil.temTamanhoValido("ABCDEFGHIJ", 2, 10), is(true));
	}

	@Test
	public void deve_retornar_true_para_texto_dentro_do_intervalo() {
	    assertThat(ValidacaoUtil.temTamanhoValido("CONT", 2, 10), is(true));
	}

	@Test
	public void deve_retornar_false_para_texto_abaixo_do_minimo() {
	    assertThat(ValidacaoUtil.temTamanhoValido("A", 2, 10), is(false));
	}

	@Test
	public void deve_retornar_false_para_texto_acima_do_maximo() {
	    assertThat(ValidacaoUtil.temTamanhoValido("ABCDEFGHIJK", 2, 10), is(false));
	}

	@Test
	public void nao_deve_retornar_true_para_texto_nulo() {
	    assertThat(ValidacaoUtil.temTamanhoValido(null, 2, 10), is(false));
	}

}
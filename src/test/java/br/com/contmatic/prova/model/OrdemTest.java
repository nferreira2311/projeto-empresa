package br.com.contmatic.prova.model;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrdemTest {

	@Test
	@Order(1)
	public void deve_executar_primeiro_teste() {
	    assertThat(1, is(1));
	}

	@Test
	@Order(2)
	public void deve_executar_segundo_teste() {
	    assertThat(2, is(2));
	}
	
}
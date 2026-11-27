package br.com.contmatic.prova.model;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class CicloDeVidaTest {

	@BeforeAll
	public static void antesDeTodos() {
	    System.out.println("Antes de todos os testes");
	}

	@BeforeEach
	public void antesDeCadaTeste() {
	    System.out.println("Antes de cada teste");
	}

	@AfterEach
	public void depoisDeCadaTeste() {
	    System.out.println("Depois de cada teste");
	}

	@AfterAll
	public static void depoisDeTodos() {
	    System.out.println("Depois de todos os testes");
	}
	
	@Test
	public void deve_executar_teste_de_ciclo_de_vida() {
	    assertThat(true, is(true));
	}

}
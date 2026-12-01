package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class ContatoTest {
	
	@Test
	void deve_ter_o_mesmo_hashCode_quando_os_emails_forem_iguais() {
		Contato contatoA = new Contato();
		contatoA.setEmail("nicolas@email.com");
		
		Contato contatoB = new Contato();
		contatoB.setEmail("nicolas@email.com");
		
		assertThat(contatoA.hashCode(), is(contatoB.hashCode()));
	}
	
	@Test
	void deve_retornar_false_quando_os_email_forem_diferentes() {
		Contato contatoA = new Contato();
		contatoA.setEmail("nicolas@email.com");
		
		Contato contatoB = new Contato();
		contatoB.setEmail("maria@email.com");
		
		assertThat(contatoA.equals(contatoB), is(false));
	}
	
	@Test
	void deve_conter_os_dados_do_contato_no_toString() {
		Contato contato = new Contato();
		contato.setNome("Nicolas");
		contato.setEmail("nicolas@email.com");
		
		Telefone telefone = new Telefone("11", "999999999");
		List<Telefone> telefones = new ArrayList<>();
		telefones.add(telefone);
		contato.setTelefones(telefones);
		
		contato.setCargo("Estagiário");
		
		String resultado = contato.toString();
		
		assertThat(resultado, containsString("Nicolas"));
		assertThat(resultado, containsString("nicolas@email.com"));
		assertThat(resultado, containsString("ddd=11"));
		assertThat(resultado, containsString("numero=999999999"));
		assertThat(resultado, containsString("Estagiário"));
	}

	@Test
	void deve_retornar_nome() {
	    Contato contato = new Contato();
	    contato.setNome("João");
	    assertThat(contato.getNome(), is("João"));
	}

	@Test
	void deve_retornar_email() {
	    Contato contato = new Contato();
	    contato.setEmail("joao@email.com");
	    assertThat(contato.getEmail(), is("joao@email.com"));
	}

	@Test
	void deve_retornar_telefones() {
	    Contato contato = new Contato();
	    Telefone telefone = new Telefone("11", "999999999");
	    
	    List<Telefone> telefones = new ArrayList<>();
	    telefones.add(telefone);
	    
	    contato.setTelefones(telefones);
	    assertThat(contato.getTelefones(), is(telefones));
	}

	@Test
	void deve_retornar_cargo() {
	    Contato contato = new Contato();
	    contato.setCargo("Analista");
	    assertThat(contato.getCargo(), is("Analista"));
	}

	@Test
	void nao_deve_ser_igual_a_objeto_nulo() {
	    Contato contato = new Contato();
	    assertThat(contato.equals(null), is(false));
	}

	@Test
	void nao_deve_ser_igual_a_objeto_de_outra_classe() {
	    Contato contato = new Contato();
	    Object objeto = new Endereco();
	    assertThat(contato.equals(objeto), is(false));
	}
	
	@Test
	void deve_ser_igual_a_si_mesmo() {
	    Contato contato = new Contato();
	    assertThat(contato.equals(contato), is(true));
	}

	@Test
	void nao_deve_ser_igual_a_contato_com_email_diferente() {
	    Contato contato1 = new Contato();
	    contato1.setEmail("primeiro@email.com");
	    Contato contato2 = new Contato();
	    contato2.setEmail("segundo@email.com");
	    assertThat(contato1.equals(contato2), is(false));
	}

	@Test
	void nao_deve_ser_igual_quando_email_for_nulo() {
	    Contato contato1 = new Contato();
	    Contato contato2 = new Contato();
	    contato2.setEmail("segundo@email.com");
	    assertThat(contato1.equals(contato2), is(false));
	}
	
	@Test
	void deve_ser_igual_quando_email_for_igual() {
	    Contato contato1 = new Contato();
	    contato1.setEmail("teste@email.com");
	    Contato contato2 = new Contato();
	    contato2.setEmail("teste@email.com");
	    assertThat(contato1.equals(contato2), is(true));
	}
	
	@Test
	void nao_deve_ser_igual_quando_os_dois_emails_forem_nulos() {
	    Contato contato1 = new Contato();
	    Contato contato2 = new Contato();
	    assertThat(contato1.equals(contato2), is(false));
	}
	
	@Test
	void deve_lancar_excecao_quando_a_lista_de_telefones_for_nula() {
	    Contato contato = new Contato();
	    assertThrows(IllegalArgumentException.class, () -> contato.setTelefones(null));
	}
	
	@Test
	void deve_aceitar_lista_de_telefones_vazia() {
	    Contato contato = new Contato();
	    List<Telefone> telefones = new ArrayList<>();
	    contato.setTelefones(telefones);
	    assertThat(contato.getTelefones(), is(telefones));
	}

}
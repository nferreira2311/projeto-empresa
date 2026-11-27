package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

public class ContatoTest {
	
	@Test
	public void deve_ter_o_mesmo_hashCode_quando_os_emails_forem_iguais() {
		Contato contatoA = new Contato();
		contatoA.setEmail("nicolas@email.com");
		
		Contato contatoB = new Contato();
		contatoB.setEmail("nicolas@email.com");
		
		assertThat(contatoA.hashCode(), is(contatoB.hashCode()));
	}
	
	@Test
	public void deve_retornar_false_quando_os_email_forem_diferentes() {
		Contato contatoA = new Contato();
		contatoA.setEmail("nicolas@email.com");
		
		Contato contatoB = new Contato();
		contatoB.setEmail("maria@email.com");
		
		assertThat(contatoA.equals(contatoB), is(false));
	}
	
	@Test
	public void deve_conter_os_dados_do_contrato_no_toString() {
		Contato contato = new Contato();
		contato.setNome("Nicolas");
		contato.setEmail("nicolas@email.com");
		contato.setTelefone("11999999999");
		contato.setCargo("Estagiário");
		
		String resultado = contato.toString();
		
		assertThat(resultado, containsString("Nicolas"));
		assertThat(resultado, containsString("nicolas@email.com"));
		assertThat(resultado, containsString("11999999999"));
		assertThat(resultado, containsString("Estagiário"));
		
	}

	@Test
	public void deve_retornar_nome() {
	    Contato contato = new Contato();
	    contato.setNome("João");
	    assertThat(contato.getNome(), is("João"));
	}

	@Test
	public void deve_retornar_email() {
	    Contato contato = new Contato();
	    contato.setEmail("joao@email.com");
	    assertThat(contato.getEmail(), is("joao@email.com"));
	}

	@Test
	public void deve_retornar_telefone() {
	    Contato contato = new Contato();
	    contato.setTelefone("11999999999");
	    assertThat(contato.getTelefone(), is("11999999999"));
	}

	@Test
	public void deve_retornar_cargo() {
	    Contato contato = new Contato();
	    contato.setCargo("Analista");
	    assertThat(contato.getCargo(), is("Analista"));
	}
	
	@Test
	public void deve_retornar_auditoria() {
	    Contato contato = new Contato();
	    Auditoria auditoria = new Auditoria();
	    contato.setAuditoria(auditoria);
	    assertThat(contato.getAuditoria(), is(auditoria));
	}
	
	@Test
	public void nao_deve_ser_igual_a_objeto_nulo() {
	    Contato contato = new Contato();
	    assertThat(contato.equals(null), is(false));
	}

	@Test
	public void nao_deve_ser_igual_a_objeto_de_outra_classe() {
	    Contato contato = new Contato();
	    Object objeto = new Auditoria();
	    assertThat(contato.equals(objeto), is(false));
	}
	
	@Test
	public void deve_ser_igual_a_si_mesmo() {
	    Contato contato = new Contato();
	    assertThat(contato.equals(contato), is(true));
	}

	@Test
	public void nao_deve_ser_igual_a_contato_com_email_diferente() {
	    Contato contato1 = new Contato();
	    contato1.setEmail("primeiro@email.com");
	    Contato contato2 = new Contato();
	    contato2.setEmail("segundo@email.com");
	    assertThat(contato1.equals(contato2), is(false));
	}

	@Test
	public void nao_deve_ser_igual_quando_email_for_nulo() {
	    Contato contato1 = new Contato();
	    Contato contato2 = new Contato();
	    contato2.setEmail("segundo@email.com");
	    assertThat(contato1.equals(contato2), is(false));
	}
	
	@Test
	public void deve_ser_igual_quando_email_for_igual() {
	    Contato contato1 = new Contato();
	    contato1.setEmail("teste@email.com");
	    Contato contato2 = new Contato();
	    contato2.setEmail("teste@email.com");
	    assertThat(contato1.equals(contato2), is(true));
	}

}
package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.containsString;

public class EnderecoTest {
	
	@Test
	public void deve_criar_uma_instancia_com_construtor_vazio() {
	    Endereco endereco = new Endereco();
	    assertThat(endereco, is(notNullValue()));
	}
	
	@Test
	public void deve_armazenar_logradouro() {
	    Endereco endereco = new Endereco();
	    endereco.setLogradouro("Avenida Ferreira");
	    assertThat(endereco.getLogradouro(), is("Avenida Ferreira"));
	}
	
	@Test
	public void deve_armazenar_numero() {
	    Endereco endereco = new Endereco();
	    endereco.setNumero(1);
	    assertThat(endereco.getNumero(), is(1));
	}
	
	@Test
	public void deve_armazenar_complemento() {
	    Endereco endereco = new Endereco();
	    endereco.setComplemento("Bloco 1");
	    assertThat(endereco.getComplemento(), is("Bloco 1"));
	}
	
	@Test
	public void deve_armazenar_bairro() {
	    Endereco endereco = new Endereco();
	    endereco.setBairro("Paulista");
	    assertThat(endereco.getBairro(), is("Paulista"));
	}
	
	@Test
	public void deve_armazenar_cidade() {
	    Endereco endereco = new Endereco();
	    endereco.setCidade("São Paulo");
	    assertThat(endereco.getCidade(), is("São Paulo"));
	}
	
	@Test
	public void deve_armazenar_estado() {
	    Endereco endereco = new Endereco();
	    endereco.setEstado("SP");
	    assertThat(endereco.getEstado(), is("SP"));
	}
	
	@Test
	public void deve_armazenar_cep() {
	    Endereco endereco = new Endereco();
	    endereco.setCep("06454-000");
	    assertThat(endereco.getCep(), is("06454-000"));
	}

	@Test
	public void deve_armazenar_auditoria() {
	    Endereco endereco = new Endereco();
	    Auditoria auditoria = new Auditoria();
	    endereco.setAuditoria(auditoria);
	    assertThat(endereco.getAuditoria(), is(auditoria));
	}
	
	@Test
	public void deve_retornar_true_quando_comparar_o_mesmo_objeto() {
	    Endereco endereco = new Endereco();
	    assertThat(endereco.equals(endereco), is(true));
	}

	@Test
	public void deve_retornar_false_quando_comparar_com_null() {
	    Endereco endereco = new Endereco();
	    assertThat(endereco.equals(null), is(false));
	}

	@Test
	public void deve_retornar_false_quando_comparar_com_objeto_de_outro_tipo() {
	    Endereco endereco = new Endereco();
	    Object outroObjeto = "Endereco";
	    assertThat(endereco.equals(outroObjeto), is(false));
	}
	
	@Test
	public void deve_retornar_true_quando_enderecos_possuirem_os_mesmos_dados() {
	    Endereco endereco1 = new Endereco();
	    endereco1.setCep("06454-000");
	    endereco1.setNumero(150);
	    endereco1.setLogradouro("Avenida Ferreira");

	    Endereco endereco2 = new Endereco();
	    endereco2.setCep("06454-000");
	    endereco2.setNumero(150);
	    endereco2.setLogradouro("Avenida Ferreira");

	    assertThat(endereco1.equals(endereco2), is(true));
	}
	
	@Test
	public void deve_retornar_false_quando_enderecos_possuirem_ceps_diferentes() {
	    Endereco endereco1 = new Endereco();
	    endereco1.setCep("06454-000");

	    Endereco endereco2 = new Endereco();
	    endereco2.setCep("06454-001");

	    assertThat(endereco1.equals(endereco2), is(false));
	}
	
	
	@Test
	public void deve_retornar_mesmo_hash_code_para_enderecos_iguais() {
	    Endereco endereco1 = new Endereco();
	    endereco1.setCep("06454-000");
	    endereco1.setNumero(150);
	    endereco1.setLogradouro("Avenida Ferreira");

	    Endereco endereco2 = new Endereco();
	    endereco2.setCep("06454-000");
	    endereco2.setNumero(150);
	    endereco2.setLogradouro("Avenida Ferreira");

	    assertThat(endereco1.hashCode(), is(endereco2.hashCode()));
	}
	
	@Test
	public void deve_conter_atributos_no_to_string() {
	    Endereco endereco = new Endereco();
	    endereco.setLogradouro("Avenida Ferreira");
	    endereco.setNumero(1);
	    endereco.setComplemento("Bloco 1");
	    endereco.setBairro("Paulista");
	    endereco.setCidade("São Paulo");
	    endereco.setEstado("SP");
	    endereco.setCep("06454-000");

	    String resultado = endereco.toString();

	    assertThat(resultado, containsString("Avenida Ferreira"));
	    assertThat(resultado, containsString("1"));
	    assertThat(resultado, containsString("Bloco 1"));
	    assertThat(resultado, containsString("Paulista"));
	    assertThat(resultado, containsString("São Paulo"));
	    assertThat(resultado, containsString("SP"));
	    assertThat(resultado, containsString("06454-000"));
	}
	
	@Test
	public void deve_retornar_falso_quando_enderecos_possuirem_numeros_diferentes() {
	    Endereco endereco1 = new Endereco();
	    endereco1.setCep("06454-000");
	    endereco1.setNumero(150);
	    endereco1.setLogradouro("Avenida Ferreira");

	    Endereco endereco2 = new Endereco();
	    endereco2.setCep("06454-000");
	    endereco2.setNumero(151);
	    endereco2.setLogradouro("Avenida Ferreira");

	    assertThat(endereco1.equals(endereco2), is(false));
	}

	@Test
	public void deve_retornar_falso_quando_enderecos_possuirem_logradouros_diferentes() {
	    Endereco endereco1 = new Endereco();
	    endereco1.setCep("06454-000");
	    endereco1.setNumero(150);
	    endereco1.setLogradouro("Avenida Ferreira");

	    Endereco endereco2 = new Endereco();
	    endereco2.setCep("06454-000");
	    endereco2.setNumero(150);
	    endereco2.setLogradouro("Avenida Brasil");

	    assertThat(endereco1.equals(endereco2), is(false));
	}

}
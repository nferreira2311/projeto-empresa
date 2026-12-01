package br.com.contmatic.prova.model;

import static java.util.Objects.nonNull;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class EmpresaTest {
	
	@Test
	void deve_criar_uma_instancia_com_construtor_vazio() {
		Empresa empresa = new Empresa(); 
		assertThat(nonNull(empresa), is(true)); 
	}
	
	@Test
	void deve_criar_uma_instancia_com_cnpj() {
		String cnpj = "87034842000142";
		Empresa empresa = new Empresa(cnpj); 
		assertThat(nonNull(empresa), is(true)); 
	    assertThat(empresa.getCnpj(), is(cnpj)); 
	}
	
	@Test
	void deve_criar_uma_instancia_com_cnpj_e_razao_social() {
		String cnpj = "87034842000142";
		String razaoSocial = "Padaria Pão Bom";
		Empresa empresa= new Empresa(cnpj, razaoSocial);
		assertThat(nonNull(empresa), is(true));
		assertThat(empresa.getCnpj(), is(cnpj));
		assertThat(empresa.getRazaoSocial(), is(razaoSocial));
	}

	@Test
	void deve_guardar_a_razao_social_informada() {
		Empresa empresa = new Empresa();
		empresa.setRazaoSocial("Padaria Pão Bom");	
		assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom"));
	}

	@Test
	void deve_retornar_o_mesmo_hashCode_para_empresas_com_o_mesmo_cnpj() {
		Empresa empresaA = new Empresa("11222333000181");
		Empresa empresaB = new Empresa("11222333000181");
		assertThat(empresaA.hashCode(), is(empresaB.hashCode()));
	}
	
	@Test
	void deve_retornar_true_quando_os_cnpjs_forem_iguais() {
		Empresa empresaA = new Empresa("11222333000181");
		Empresa empresaB = new Empresa("11222333000181");
		assertThat(empresaA.equals(empresaB), is(true));
	}
	
	@Test
	void deve_retornar_false_quando_os_cnpjs_forem_diferentes() {
		Empresa empresaA = new Empresa("11444777000161");
		Empresa empresaB = new Empresa("11222333000181");
		assertThat(empresaA.equals(empresaB), is(false));
	}

	@Test
	void deve_definir_lista_de_contatos() { 
		Empresa empresa = new Empresa();
		List<Contato> contatos = new ArrayList<>();
		Contato contato = new Contato();
		contatos.add(contato);
		empresa.setContatos(contatos);
		assertThat(empresa.getContatos().size(), is(1));
	}
	
	@Test
	void deve_definir_lista_de_contatos_vazia() { 
		Empresa empresa = new Empresa();
		List<Contato> contatos = new ArrayList<>();
		empresa.setContatos(contatos);
		assertThat(empresa.getContatos().isEmpty(), is(true)); 
	}

	@Test
	void deve_armazenar_cnpj() {
	    Empresa empresa = new Empresa();
	    String cnpj = "11222333000181";
	    empresa.setCnpj(cnpj);
	    assertThat(empresa.getCnpj(), is(cnpj));
	}
	
	@Test
	void deve_armazenar_nome_fantasia() { 
		Empresa empresa = new Empresa();
		empresa.setNomeFantasia("Padaria Pão Bom");
		assertThat(empresa.getNomeFantasia(), is("Padaria Pão Bom"));
	}
	
	@Test
	void deve_armazenar_data_abertura() {
		Empresa empresa = new Empresa();
		LocalDate data = LocalDate.of(2026, 11, 03);
		empresa.setDataAbertura(data);
		assertThat(empresa.getDataAbertura(), is(data));
	}

	@Test
	void deve_armazenar_capital_social() {
		Empresa empresa = new Empresa();
		BigDecimal capital = new BigDecimal("50000.00");
		empresa.setCapitalSocial(capital);
		assertThat(empresa.getCapitalSocial(), is(capital));	
	}
	
	@Test
	void deve_armazenar_status_ativo_da_empresa() {
		Empresa empresa = new Empresa();
		empresa.setAtiva(true);
		assertThat(empresa.getAtiva(), is(true));
	}

	@Test
	void deve_armazenar_status_inativo_da_empresa() {
		Empresa empresa = new Empresa();
		empresa.setAtiva(false);
		assertThat(empresa.getAtiva(), is(false));
	}

	@Test
	void deve_retornar_true_quando_comparar_a_mesma_empresa() {
	    Empresa empresa = new Empresa("11222333000181");
	    assertThat(empresa.equals(empresa), is(true));
	}

	@Test
	void deve_retornar_false_quando_comparar_empresa_com_nulo() {
	    Empresa empresa = new Empresa("11222333000181");
	    assertThat(empresa.equals(null), is(false));
	}
	
	@Test
	void deve_retornar_false_quando_comparar_empresa_com_outro_tipo() {
	    Empresa empresa = new Empresa("11222333000181");
	    Object outroObjeto = "11222333000181";
	    assertThat(empresa.equals(outroObjeto), is(false));
	}
	
	@Test
	void deve_retornar_dados_da_empresa_no_toString() {
	    Empresa empresa = new Empresa("11222333000181", "Padaria Pão Bom");

	    empresa.setNomeFantasia("Pão Bom");
	    empresa.setDataAbertura(LocalDate.of(2026, 11, 3));
	    empresa.setCapitalSocial(new BigDecimal("50000.00"));
	    empresa.setAtiva(true);

	    String resultado = empresa.toString();

	    assertThat(resultado, containsString("11222333000181"));
	    assertThat(resultado, containsString("Padaria Pão Bom"));
	    assertThat(resultado, containsString("Pão Bom"));
	    assertThat(resultado, containsString("2026-11-03"));
	    assertThat(resultado, containsString("50000.00"));
	    assertThat(resultado, containsString("true"));
	    assertThat(resultado, containsString("Contatos:"));
	}

	@Test
	void deve_retornar_false_quando_cnpj_da_empresa_for_nulo() {
	    Empresa empresaA = new Empresa();
	    Empresa empresaB = new Empresa();
	    assertThat(empresaA.equals(empresaB), is(false));
	}
	
	@Test
	void deve_lancar_excecao_quando_lista_de_contatos_for_nula() {
	    Empresa empresa = new Empresa();
	    assertThrows(IllegalArgumentException.class, () -> empresa.setContatos(null));
	}

}
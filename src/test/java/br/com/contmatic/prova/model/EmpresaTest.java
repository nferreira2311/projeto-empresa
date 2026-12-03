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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EmpresaTest {

    private Empresa empresa;

    @BeforeEach
    void setUp() {
        empresa = new Empresa();
    }

    @Test
    void deve_criar_instancia_com_construtor_vazio() {
        assertThat(nonNull(empresa), is(true)); 
    }

    @Test
    void deve_criar_instancia_com_cnpj() {
        String cnpj = "87034842000142";
        Empresa novaEmpresa = new Empresa(cnpj);
        assertThat(nonNull(novaEmpresa), is(true)); 
        assertThat(novaEmpresa.getCnpj(), is(cnpj)); 
    }

    @Test
    void deve_criar_instancia_com_cnpj_razao_social() { 
        String cnpj = "87034842000142";
        String razaoSocial = "Padaria Pão Bom";
        Empresa novaEmpresa = new Empresa(cnpj, razaoSocial);
        assertThat(nonNull(empresa), is(true));
        assertThat(novaEmpresa.getCnpj(), is(cnpj));
        assertThat(novaEmpresa.getRazaoSocial(), is(razaoSocial));
    }

    @Test
    void deve_armazenar_cnpj() {
        String cnpj = "11222333000181";
        empresa.setCnpj(cnpj);
        assertThat(empresa.getCnpj(), is(cnpj));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(null));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj("   "));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_for_invalido() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj("11222333000180"));
    }

    @Test
    void deve_guardar_razao_social_informada() {
        empresa.setRazaoSocial("Padaria Pão Bom");	
        assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom"));
    }

    @Test
    void deve_lancar_excecao_quando_razao_social_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial(null));
    }

    @Test
    void deve_lancar_excecao_quando_razao_social_for_vazia() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial("   "));
    }

    @Test
    void deve_lancar_excecao_quando_razao_social_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial("A"));
    }

    @Test
    void deve_lancar_excecao_quando_razao_social_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial(nome));
    }

    @Test
    void deve_armazenar_nome_fantasia() { 
        empresa.setNomeFantasia("Padaria Pão Bom");
        assertThat(empresa.getNomeFantasia(), is("Padaria Pão Bom"));
    }

    @Test
    void deve_lancar_excecao_quando_nome_fantasia_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setNomeFantasia(null));
    }

    @Test
    void deve_lancar_excecao_quando_nome_fantasia_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setNomeFantasia("   "));
    }

    @Test
    void deve_lancar_excecao_quando_nome_fantasia_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setNomeFantasia("A"));
    }

    @Test
    void deve_lancar_excecao_quando_nome_fantasia_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> empresa.setNomeFantasia(nome));
    }

    @Test
    void deve_armazenar_data_abertura() {
        LocalDate data = LocalDate.now();
        empresa.setDataAbertura(data);
        assertThat(empresa.getDataAbertura(), is(data));
    }

    @Test
    void deve_lancar_excecao_quando_data_abertura_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setDataAbertura(null));
    }

    @Test
    void deve_lancar_excecao_quando_data_abertura_for_anterior() {
    	LocalDate ontem = LocalDate.now().minusDays(1);
        assertThrows(IllegalArgumentException.class, () -> empresa.setDataAbertura(ontem));
    }

    @Test
    void deve_lancar_excecao_quando_data_abertura_for_futura() {
    	LocalDate amanha = LocalDate.now().plusDays(1);
        assertThrows(IllegalArgumentException.class, () -> empresa.setDataAbertura(amanha));
    }

    @Test
    void deve_armazenar_capital_social() {
        BigDecimal capital = new BigDecimal("50000.00");
        empresa.setCapitalSocial(capital);
        assertThat(empresa.getCapitalSocial(), is(capital));	
    }

    @Test
    void deve_lancar_excecao_quando_capital_social_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setCapitalSocial(null));
    }

    @Test
    void deve_lancar_excecao_quando_capital_social_for_zero() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setCapitalSocial(BigDecimal.ZERO));
    }

    @Test
    void deve_lancar_excecao_quando_capital_social_for_negativo() {
    	BigDecimal valor = new BigDecimal(-100.00);
        assertThrows(IllegalArgumentException.class, () -> empresa.setCapitalSocial(valor));
    }

    @Test
    void deve_armazenar_status_ativo_da_empresa() {
        empresa.setAtiva(true);
        assertThat(empresa.getAtiva(), is(true));
    }

    @Test
    void deve_armazenar_status_inativo_da_empresa() {
        empresa.setAtiva(false);
        assertThat(empresa.getAtiva(), is(false));
    }

    @Test
    void deve_lancar_excecao_quando_status_ativo_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setAtiva(null));
    }

    @Test
    void deve_definir_lista_de_contatos() { 
        List<Contato> contatos = new ArrayList<>();
        Contato contato = new Contato();
        contatos.add(contato);
        empresa.setContatos(contatos);
        assertThat(empresa.getContatos().size(), is(1));
    }

    @Test
    void deve_lancar_excecao_quando_lista_de_contatos_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setContatos(null));
    }

    @Test
    void deve_lancar_excecao_quando_lista_de_contatos_for_vazia() {
        assertThrows(IllegalArgumentException.class, () -> empresa.setContatos(List.of()));
    }

    @Test
    void deve_retornar_true_quando_os_cnpjs_forem_iguais() {
        empresa.setCnpj("11222333000181");
        Empresa empresaB = new Empresa("11222333000181");
        assertThat(empresa.equals(empresaB), is(true));
    }

    @Test
    void deve_retornar_false_quando_os_cnpjs_forem_diferentes() {
        empresa.setCnpj("11444777000161");
        Empresa empresaB = new Empresa("11222333000181");
        assertThat(empresa.equals(empresaB), is(false));
    }

    @Test
    void deve_retornar_false_quando_cnpj_da_empresa_for_nulo() {
        Empresa empresaB = new Empresa();
        assertThat(empresa.equals(empresaB), is(false));
    }

    @Test
    void deve_retornar_true_quando_comparar_a_mesma_empresa() {
        empresa.setCnpj("11222333000181");
        assertThat(empresa.equals(empresa), is(true));
    }

    @Test
    void deve_retornar_false_quando_comparar_empresa_com_nulo() {
       empresa.setCnpj("11222333000181");
        assertThat(empresa.equals(null), is(false));
    }

    @Test
    void deve_retornar_false_quando_comparar_empresa_com_outro_tipo() {
        empresa.setCnpj("11222333000181");
        Object outroObjeto = "11222333000181";
        assertThat(empresa.equals(outroObjeto), is(false));
    }

    @Test
    void deve_retornar_mesmo_hashCode_para_empresas_com_mesmo_cnpj() {
        empresa.setCnpj("11222333000181");
        Empresa empresaB = new Empresa("11222333000181");
        assertThat(empresa.hashCode(), is(empresaB.hashCode()));
    }

    @Test
    void deve_retornar_dados_da_empresa_no_toString() {
        Empresa novaEmpresa = new Empresa("11222333000181", "Padaria Pão Bom");
        novaEmpresa.setNomeFantasia("Pão Bom");
        novaEmpresa.setDataAbertura(LocalDate.now());
        novaEmpresa.setCapitalSocial(new BigDecimal("50000.00"));
        novaEmpresa.setAtiva(true);
        String resultado = novaEmpresa.toString();
        assertThat(resultado, containsString("11222333000181"));
        assertThat(resultado, containsString("Padaria Pão Bom"));
        assertThat(resultado, containsString("Pão Bom"));
        assertThat(resultado, containsString("2026-12-03"));
        assertThat(resultado, containsString("50000.00"));
        assertThat(resultado, containsString("true"));
        assertThat(resultado, containsString("Contatos:"));
    }

}
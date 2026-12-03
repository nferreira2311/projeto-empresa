package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EnderecoTest {

    private Endereco endereco;

    @BeforeEach
    void setUp() {
        endereco = new Endereco();
    }

    @Test
    void deve_criar_instancia_com_construtor_vazio() {
        assertThat(endereco, is(notNullValue()));
    }

    @Test
    void deve_armazenar_logradouro() {
        endereco.setLogradouro("Avenida Ferreira");
        assertThat(endereco.getLogradouro(), is("Avenida Ferreira"));
    }

    @Test
    void deve_armazenar_numero() {
        endereco.setNumero(1);
        assertThat(endereco.getNumero(), is(1));
    }

    @Test
    void deve_armazenar_complemento() {
        endereco.setComplemento("Bloco 1");
        assertThat(endereco.getComplemento(), is("Bloco 1"));
    }

    @Test
    void deve_armazenar_bairro() {
        endereco.setBairro("Paulista");
        assertThat(endereco.getBairro(), is("Paulista"));
    }

    @Test
    void deve_armazenar_cidade() {
        endereco.setCidade("São Paulo");
        assertThat(endereco.getCidade(), is("São Paulo"));
    }

    @Test
    void deve_armazenar_estado() {
        endereco.setEstado("SP");
        assertThat(endereco.getEstado(), is("SP"));
    }

    @Test
    void deve_armazenar_cep() {
        endereco.setCep("06454-000");
        assertThat(endereco.getCep(), is("06454-000"));
    }

    @Test
    void deve_lancar_excecao_quando_logradouro_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(null));
    }

    @Test
    void deve_lancar_excecao_quando_logradouro_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro("   "));
    }

    @Test
    void deve_lancar_excecao_quando_logradouro_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro("A"));
    }

    @Test
    void deve_lancar_excecao_quando_logradouro_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(nome));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(null));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_zero() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(0));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_negativo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(-1));
    }

    @Test
    void deve_lancar_excecao_quando_complemento_ultrapassar_cinquenta_caracteres() {
    	String nome ="A".repeat(51);
        assertThrows(IllegalArgumentException.class, () -> endereco.setComplemento(nome));
    }

    @Test
    void deve_lancar_excecao_quando_bairro_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setBairro(null));
    }

    @Test
    void deve_lancar_excecao_quando_bairro_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setBairro("   "));
    }

    @Test
    void deve_lancar_excecao_quando_bairro_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setBairro("A"));
    }

    @Test
    void deve_lancar_excecao_quando_bairro_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> endereco.setBairro(nome));
    }

    @Test
    void deve_lancar_excecao_quando_cidade_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(null));
    }

    @Test
    void deve_lancar_excecao_quando_cidade_for_vazia() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCidade("   "));
    }

    @Test
    void deve_lancar_excecao_quando_cidade_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCidade("A"));
    }

    @Test
    void deve_lancar_excecao_quando_cidade_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(nome));
    }

    @Test
    void deve_lancar_excecao_quando_estado_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setEstado(null));
    }

    @Test
    void deve_lancar_excecao_quando_estado_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setEstado("   "));
    }

    @Test
    void deve_lancar_excecao_quando_estado_tiver_sigla_invalida() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setEstado("XX"));
    }

    @Test
    void deve_lancar_excecao_quando_cep_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCep(null));
    }

    @Test
    void deve_lancar_excecao_quando_cep_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCep("   "));
    }

    @Test
    void deve_lancar_excecao_quando_cep_tiver_formato_invalido() {
        assertThrows(IllegalArgumentException.class, () -> endereco.setCep("0645A-000"));
    }

    @Test
    void deve_retornar_true_quando_comparar_o_mesmo_objeto() {
        assertThat(endereco.equals(endereco), is(true));
    }

    @Test
    void deve_retornar_false_quando_comparar_com_null() {
        assertThat(endereco.equals(null), is(false));
    }

    @Test
    void deve_retornar_false_quando_comparar_com_objeto_de_outro_tipo() {
        Object outroObjeto = "Endereco";
        assertThat(endereco.equals(outroObjeto), is(false));
    }

    @Test
    void deve_retornar_true_quando_enderecos_possuirem_mesmos_dados() {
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
    void deve_retornar_false_quando_enderecos_possuirem_ceps_diferentes() {
        Endereco endereco1 = new Endereco();
        endereco1.setCep("06454-000");
        Endereco endereco2 = new Endereco();
        endereco2.setCep("06454-001");
        assertThat(endereco1.equals(endereco2), is(false));
    }

    @Test
    void deve_retornar_falso_quando_enderecos_possuirem_numeros_diferentes() {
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
    void deve_retornar_falso_quando_enderecos_possuirem_logradouros_diferentes() {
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

    @Test
    void deve_retornar_mesmo_hash_code_para_enderecos_iguais() {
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
    void deve_conter_atributos_no_to_string() {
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

}
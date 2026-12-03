package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TelefoneTest {

    private Telefone telefone;

    @BeforeEach
    void setUp() {
        telefone = new Telefone("11", "987654321");
    }
    
    @Test
    void deve_instanciar_telefone_com_construtor_vazio() {
        assertThat(telefone, is(notNullValue()));
    }

    @Test
    void deve_instanciar_telefone_com_ddd_e_numero() {
        assertThat(telefone.getDdd(), is("11"));
        assertThat(telefone.getNumero(), is("987654321"));   
    }

    @Test
    void deve_definir_ddd_quando_valor_for_valido() {
        telefone.setDdd("11");
        assertThat(telefone.getDdd(), is("11"));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd(null));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("   "));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_for_menor_que_tamanho_minimo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("1"));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_for_maior_que_tamanho_maximo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("119"));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_conter_letras() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("AB"));
    }

    @Test
    void deve_lancar_excecao_quando_ddd_tiver_tamanho_valido_mas_formato_invalido() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("1A"));
    }

    @Test
    void deve_definir_numero_quando_valor_for_valido() {
        telefone.setNumero("987654321");
        assertThat(telefone.getNumero(), is("987654321"));
    }

    @Test
    void deve_definir_numero_quando_tiver_oito_digitos() {
        telefone.setNumero("34567890");
        assertThat(telefone.getNumero(), is("34567890"));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(null));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("   "));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_menor_que_tamanho_minimo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("1234567"));
    }

    @Test
    void deve_lancar_excecao_quando_numero_for_maior_que_tamanho_maximo() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("1234567890"));
    }

    @Test
    void deve_lancar_excecao_quando_numero_conter_letras() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("12345678A"));
    }

    @Test
    void deve_lancar_excecao_quando_numero_tiver_tamanho_valido_mas_formato_invalido() {
        assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("1234567A"));
    }

    @Test
    void deve_retornar_verdadeiro_quando_comparar_telefone_com_ele_mesmo() {
        assertThat(telefone.equals(telefone), is(true));
    }

    @Test
    void deve_retornar_falso_quando_comparar_telefone_com_null() {
        assertThat(telefone.equals(null), is(false));
    }

    @Test
    void deve_retornar_falso_quando_comparar_telefone_com_objeto_de_outra_classe() {
        Object objeto = new Object();
        assertThat(telefone.equals(objeto), is(false));
    }

    @Test
    void deve_retornar_verdadeiro_quando_telefones_tiverem_mesmo_ddd_e_numero() {
        Telefone telefone1 = new Telefone("11", "987654321");
        Telefone telefone2 = new Telefone("11", "987654321");
        assertThat(telefone1.equals(telefone2), is(true));
    }

    @Test
    void deve_retornar_falso_quando_telefones_tiverem_ddd_diferente() {
        Telefone telefone1 = new Telefone("11", "987654321");
        Telefone telefone2 = new Telefone("21", "987654321");
        assertThat(telefone1.equals(telefone2), is(false));
    }

    @Test
    void deve_retornar_falso_quando_telefones_tiverem_numero_diferente() {
        Telefone telefone1 = new Telefone("11", "987654321");
        Telefone telefone2 = new Telefone("11", "912345678");
        assertThat(telefone1.equals(telefone2), is(false));
    }

    @Test
    void deve_retornar_verdadeiro_quando_telefones_tiverem_ambos_atributos_nulos() {
    	Telefone telefone1 = new Telefone();
    	Telefone telefone2 = new Telefone();
        assertThat(telefone1.equals(telefone2), is(true));
    }

    @Test
    void deve_retornar_falso_quando_ddd_for_nulo_em_apenas_um_telefone() {
        Telefone telefone2 = new Telefone();
        assertThat(telefone.equals(telefone2), is(false));
    }

    @Test
    void deve_retornar_falso_quando_numero_for_nulo_em_apenas_um_telefone() {
        Telefone telefone2 = new Telefone();
        telefone.setDdd("11");
        assertThat(telefone.equals(telefone2), is(false));
    }

    @Test
    void deve_retornar_mesmo_hashcode_quando_telefones_forem_iguais() {
        Telefone telefone1 = new Telefone("11", "987654321");
        Telefone telefone2 = new Telefone("11", "987654321");
        assertThat(telefone1.hashCode(), is(telefone2.hashCode()));
    }

    @Test
    void deve_retornar_mesmo_hashcode_quando_ambos_atributos_forem_nulos() {
    	Telefone telefone1 = new Telefone();
        Telefone telefone2 = new Telefone();
        assertThat(telefone1.hashCode(), is(telefone2.hashCode()));
    }

    @Test
    void deve_retornar_representacao_textual_do_telefone() {
        assertThat(telefone.toString(), is("Telefone: [DDD: 11, Número: 987654321]"));
    }

}
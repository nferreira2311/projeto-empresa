package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContatoTest {

    private Contato contato;

    @BeforeEach
    void setUp() {
        contato = new Contato();
    }

    @Test
    void deve_retornar_nome() {
        contato.setNome("João");
        assertThat(contato.getNome(), is("João"));
    }

    @Test
    void deve_retornar_email() {
        contato.setEmail("joao@email.com");
        assertThat(contato.getEmail(), is("joao@email.com"));
    }

    @Test
    void deve_retornar_telefones() {
        Telefone telefone = new Telefone("11", "999999999");
        List<Telefone> telefones = new ArrayList<>();
        telefones.add(telefone);
        contato.setTelefones(telefones);
        assertThat(contato.getTelefones(), is(telefones));
    }

    @Test
    void deve_retornar_cargo() {
        contato.setCargo("Estagiário");
        assertThat(contato.getCargo(), is("Estagiário"));
    }

    @Test
    void deve_lancar_excecao_quando_nome_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> contato.setNome(null));
    }

    @Test
    void deve_lancar_excecao_quando_nome_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> contato.setNome("   "));
    }

    @Test
    void deve_lancar_excecao_quando_nome_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> contato.setNome("A"));
    }

    @Test
    void deve_lancar_excecao_quando_nome_ultrapassar_cem_caracteres() {
        String nome = "A".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> contato.setNome(nome));
    }

    @Test
    void deve_lancar_excecao_quando_email_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> contato.setEmail(null));
    }

    @Test
    void deve_lancar_excecao_quando_email_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> contato.setEmail("   "));
    }

    @Test
    void deve_lancar_excecao_quando_email_tiver_menos_de_cinco_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> contato.setEmail("abc"));
    }

    @Test
    void deve_lancar_excecao_quando_email_ultrapassar_cem_caracteres() {
    	String nome = "A".repeat(95);
        assertThrows(IllegalArgumentException.class, () -> contato.setEmail(nome + "@bb.co"));
    }

    @Test
    void deve_lancar_excecao_quando_email_tiver_formato_invalido() {
        assertThrows(IllegalArgumentException.class, () -> contato.setEmail("email-invalido"));
    }

    @Test
    void deve_lancar_excecao_quando_lista_de_telefones_for_nula() {
        assertThrows(IllegalArgumentException.class, () -> contato.setTelefones(null));
    }

    @Test
    void deve_lancar_excecao_quando_lista_de_telefones_for_vazia() {
        assertThrows(IllegalArgumentException.class, () -> contato.setTelefones(List.of()));
    }

    @Test
    void deve_lancar_excecao_quando_cargo_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> contato.setCargo(null));
    }

    @Test
    void deve_lancar_excecao_quando_cargo_for_vazio() {
        assertThrows(IllegalArgumentException.class, () -> contato.setCargo("   "));
    }

    @Test
    void deve_lancar_excecao_quando_cargo_tiver_menos_de_dois_caracteres() {
        assertThrows(IllegalArgumentException.class, () -> contato.setCargo("A"));
    }

    @Test
    void deve_lancar_excecao_quando_cargo_ultrapassar_cinquenta_caracteres() {
    	String nome = "A".repeat(51);
        assertThrows(IllegalArgumentException.class, () -> contato.setCargo(nome));
    }

    @Test
    void deve_ser_igual_a_si_mesmo() {
        assertThat(contato.equals(contato), is(true));
    }

    @Test
    void nao_deve_ser_igual_a_objeto_nulo() {
        assertThat(contato.equals(null), is(false));
    }

    @Test
    void nao_deve_ser_igual_a_objeto_de_outra_classe() {
        Object objeto = new Endereco();
        assertThat(contato.equals(objeto), is(false));
    }

    @Test
    void deve_ser_igual_quando_email_for_igual() {
        contato.setEmail("teste@email.com");
        Contato contato2 = new Contato();
        contato2.setEmail("teste@email.com");
        assertThat(contato.equals(contato2), is(true));
    }

    @Test
    void deve_retornar_false_quando_os_email_forem_diferentes() {
        contato.setEmail("nicolas@email.com");
        Contato contatoB = new Contato();
        contatoB.setEmail("maria@email.com");
        assertThat(contato.equals(contatoB), is(false));
    }

    @Test
    void nao_deve_ser_igual_a_contato_com_email_diferente() { 
        contato.setEmail("primeiro@email.com");
        Contato contato2 = new Contato();
        contato2.setEmail("segundo@email.com");
        assertThat(contato.equals(contato2), is(false));
    }

    @Test
    void nao_deve_ser_igual_quando_email_for_nulo() {
        Contato contato2 = new Contato();
        contato2.setEmail("segundo@email.com");
        assertThat(contato.equals(contato2), is(false));
    }

    @Test
    void nao_deve_ser_igual_quando_dois_emails_forem_nulos() {
        Contato contato2 = new Contato();
        assertThat(contato.equals(contato2), is(false));
    }

    @Test
    void deve_ter_mesmo_hashCode_quando_emails_forem_iguais() {
        contato.setEmail("nicolas@email.com");
        Contato contatoB = new Contato();
        contatoB.setEmail("nicolas@email.com");
        assertThat(contato.hashCode(), is(contatoB.hashCode()));
    }

    @Test
    void deve_conter_dados_do_contato_no_toString() {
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
        assertThat(resultado, containsString("DDD: 11"));
        assertThat(resultado, containsString("Número: 999999999"));
        assertThat(resultado, containsString("Estagiário"));
    }

}
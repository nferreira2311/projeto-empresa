package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.CpfUtil.validateCpf;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

public class CpfUtilTest {

    @Test
    void deve_validar_cpf_com_mascara() {
        assertDoesNotThrow(() -> validateCpf("397.282.460-21"));
    }

    @Test
    void deve_validar_cpf_sem_mascara() {
        assertDoesNotThrow(() -> validateCpf("73818059012"));
    }

    @Test
    void deve_validar_cpf_com_primeiro_digito_verificador_zero() {
        assertDoesNotThrow(() -> validateCpf("87386301502"));
    }

    @Test
    void deve_validar_cpf_com_segundo_digito_verificador_zero() {
        assertDoesNotThrow(() -> validateCpf("762.943.750-10"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_for_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf(null));
        assertThat(excecao.getMessage(), is("O campo cpf não pode ser nulo"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_for_vazio() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf(""));
        assertThat(excecao.getMessage(), is("O campo cpf não pode ser vazio"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_conter_apenas_espacos() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("  "));
        assertThat(excecao.getMessage(), is("O campo cpf não pode ser vazio"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_tiver_quantidade_incorreta_de_digitos() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("123456789"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_tiver_mascara_incorreta() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("529.982247-25"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_conter_letras() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("ABC.982.248-26"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_sem_mascara_conter_letras() {
        assertThrows(IllegalArgumentException.class, () -> validateCpf("397282460A1"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_conter_caracteres_especiais() {
        assertThrows(IllegalArgumentException.class, () -> validateCpf("397.282.460@21"));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_valido_tiver_espacos_nas_extremidades() {
        assertThrows(IllegalArgumentException.class, () -> validateCpf(" 397.282.460-21 "));
    }

    @Test
    void deve_lancar_excecao_quando_cpf_tiver_todos_digitos_iguais() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("11111111111"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_primeiro_digito_verificador_estiver_incorreto() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("529.982.247-35"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_segundo_digito_verificador_estiver_incorreto() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> validateCpf("529.982.248-05"));
        assertThat(excecao.getMessage(), is("O CPF informado é inválido. Digite um CPF válido!"));
    }

}
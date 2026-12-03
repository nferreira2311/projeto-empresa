package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.CnpjUtil.validateCnpj;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

public class CnpjUtilTest {

    @Test
    void deve_validar_cnpj_com_mascara() {
        assertDoesNotThrow(() -> validateCnpj("59.197.050/0001-53"));
    }

    @Test
    void deve_validar_cnpj_sem_mascara() {
        assertDoesNotThrow(() -> validateCnpj("46520214000190"));
    }

    @Test
    void deve_validar_cnpj_quando_resto_do_primeiro_digito_verificador_for_zero() {
        assertDoesNotThrow(() -> validateCnpj("86867903932700"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_for_nulo() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj(null));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_quando_cnpj_for_nulo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> validateCnpj(null));
        assertThat(exception.getMessage(),is("O campo cnpj não pode ser nulo"));
    }

    @Test
    void deve_lancar_excecao_se_cnpj_estiver_vazio() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj(""));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_quando_cnpj_for_vazio() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> validateCnpj(""));
        assertThat(exception.getMessage(),is("O campo cnpj não pode ser vazio"));
    }

    @Test
    void deve_lancar_excecao_se_cnpj_estiver_com_espaco() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj(" "));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_quando_cnpj_conter_apenas_espacos() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> validateCnpj(" "));
        assertThat(exception.getMessage(),is("O campo cnpj não pode ser vazio"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_tiver_quantidade_incorreta_de_digitos() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("123456789"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_formatado_tiver_quantidade_incorreta_de_digitos() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("12.345.678/9012-3"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_limpo_tiver_quantidade_incorreta_de_digitos() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("123456789012"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_tiver_mascara_incorreta() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("59.197.050/000153"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_conter_letras() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("AB.197.050/0001-53"));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_quando_cnpj_conter_letras() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> validateCnpj("AB.197.050/0001-53"));
        assertThat(exception.getMessage(), is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_conter_letras_e_numeros() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("59197050000A53"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_conter_caracteres_especiais() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("59.197.050/0001@53"));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_de_cnpj_invalido_quando_cnpj_conter_espacos_nas_extremidades() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> validateCnpj(" 59.197.050/0001-53 "));
        assertThat(exception.getMessage(), is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_tiver_todos_digitos_iguais() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("11.111.111/1111-11"));
    }

    @Test
    void deve_lancar_excecao_quando_digitos_verificadores_estiverem_incorretos() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("11.222.333/0001-80"));
    }

    @Test
    void deve_lancar_excecao_quando_primeiro_digito_verificador_estiver_incorreto() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("59.197.050/0001-63"));
    }

    @Test
    void deve_lancar_excecao_quando_segundo_digito_verificador_estiver_incorreto() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("59.197.050/0001-54"));
    }

    @Test
    void deve_lancar_excecao_quando_cnpj_sem_mascara_tiver_digitos_verificadores_incorretos() {
        assertThrows(IllegalArgumentException.class, () -> validateCnpj("11222333000180"));
    }

    @Test
    void deve_lancar_excecao_com_mensagem_quando_formato_estiver_incorreto() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> validateCnpj("123456789"));
        assertThat(exception.getMessage(), is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
    }

}
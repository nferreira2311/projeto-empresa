package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.CnpjUtil.isCnpjValido;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static br.com.contmatic.prova.util.CnpjUtil.getMensagemValidacaoCnpj;

import org.junit.jupiter.api.Test;

public class CnpjUtilTest {
	
	@Test
	public void deve_retornar_true_quando_cnpj_for_valido_com_mascara() {
		boolean resultado = isCnpjValido("59.197.050/0001-53"); 
		assertThat(resultado, is(true)); 
	}
	
	@Test
	public void deve_retornar_mensagem_vazia_quando_cnpj_for_valido() {
	    String resultado = getMensagemValidacaoCnpj("59.197.050/0001-53");
	    assertThat(resultado, is(""));
	}
	
	@Test
	public void deve_retornar_true_quando_cnpj_for_valido_sem_mascara() {
		boolean resultado = isCnpjValido("46520214000190"); 
		assertThat(resultado, is(true)); 
	}
	
	@Test
	public void deve_retornar_mensagem_vazia_quando_cnpj_valido_estiver_sem_mascara() {
	    String resultado = getMensagemValidacaoCnpj("46520214000190");
	    assertThat(resultado, is(""));
	}
	
    @Test
	public void deve_retornar_false_quando_cnpj_tiver_mascara_incorreta() {
	    boolean resultado = isCnpjValido("59.197.050/000153");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_tiver_quantidade_incorreta_de_digitos() {
		boolean resultado = isCnpjValido("123456789");
		assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_cnpj_invalido_quando_formato_estiver_incorreto() {
	    String resultado = getMensagemValidacaoCnpj("123456789");
	    assertThat(resultado, is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_tiver_todos_os_digitos_iguais() {
		boolean resultado = isCnpjValido("11.111.111/1111-11");
		assertThat(resultado, is(false));
	}

	@Test
	public void deve_retornar_false_quando_digitos_verificadores_estiverem_incorretos() {
		boolean resultado = isCnpjValido("11.222.333/0001-80");
		assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_primeiro_digito_verificador_estiver_incorreto() {
		boolean resultado = isCnpjValido("59.197.050/000163");
		assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_segundo_digito_verificador_estiver_incorreto() {
	    boolean resultado = isCnpjValido("59.197.050/0001-54");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_sem_mascara_tiver_digitos_verificadores_incorretos() {
	    boolean resultado = isCnpjValido("11222333000180");
	    assertThat(resultado, is(false));
	}

	@Test
	public void deve_retornar_false_quando_cnpj_conter_letras() {
	    boolean resultado = isCnpjValido("AB.197.050/0001-53");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_cnpj_invalido_quando_cnpj_conter_letras() {
	    String resultado = getMensagemValidacaoCnpj("AB.197.050/0001-53");
	    assertThat(resultado, is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_conter_caracteres_especiais() {
	    boolean resultado = isCnpjValido("59.197.050/0001@53");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_conter_letras_e_numeros() {
	    boolean resultado = isCnpjValido("59197050000A53");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_cnpj_invalido_quando_cnpj_conter_espacos_nas_extremidades() {
	    String resultado = getMensagemValidacaoCnpj(" 59.197.050/0001-53 ");
	    assertThat(resultado, is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_for_nulo() {
		boolean resultado = isCnpjValido(null);
		assertThat(resultado, is(false));	
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cnpj_for_nulo() {
	    String resultado = getMensagemValidacaoCnpj(null);
	    assertThat(resultado, is("O CNPJ deve ser informado!"));
	}
	
	@Test
	public void deve_retornar_false_quando_cnpj_formatado_tiver_quantidade_incorreta_de_digitos() {
	    boolean resultado = isCnpjValido("12.345.678/9012-3");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_se_o_cnpj_estiver_com_espaco() {
		boolean resultado = isCnpjValido(" ");
		assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cnpj_conter_apenas_espacos() {
	    String resultado = getMensagemValidacaoCnpj(" ");
	    assertThat(resultado, is("O CNPJ deve ser informado!"));
	}
	
	@Test
	public void deve_retornar_false_se_o_cnpj_estiver_vazio() {
		boolean resultado = isCnpjValido("");
		assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cnpj_estiver_vazio() {
	    String resultado = getMensagemValidacaoCnpj("");
	    assertThat(resultado, is("O CNPJ deve ser informado!"));
	}

}
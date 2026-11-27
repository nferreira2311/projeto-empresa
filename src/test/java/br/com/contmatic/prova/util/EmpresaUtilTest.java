package br.com.contmatic.prova.util;

import org.junit.jupiter.api.Test;

import static br.com.contmatic.prova.util.EmpresaUtil.isRazaoSocialValida;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static br.com.contmatic.prova.util.EmpresaUtil.isCnpjValido;
import static br.com.contmatic.prova.util.EmpresaUtil.getMensagemValidacaoCnpj;

import static br.com.contmatic.prova.util.EmpresaUtil.getMensagemValidacaoRazaoSocial;

public class EmpresaUtilTest {

	@Test
	public void deve_retornar_true_quando_razao_social_tiver_tamanho_minimo() {
	    boolean resultado = isRazaoSocialValida("AB");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_razao_social_tiver_tamanho_maximo() {
	    String razaoSocial = "A".repeat(100);
	    boolean resultado = isRazaoSocialValida(razaoSocial);
	    assertThat(resultado, is(true));
	}
	
	@Test
	public void nao_deve_retornar_true_quando_razao_social_for_null() {
	    boolean resultado = isRazaoSocialValida(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_razao_social_for_vazia() {
	    boolean resultado = isRazaoSocialValida("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_razao_social_tiver_apenas_espacos() {
	    boolean resultado = isRazaoSocialValida("   ");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_razao_social_tiver_menos_que_dois_caracteres() {
	    boolean resultado = isRazaoSocialValida("A");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_razao_social_ultrapassar_cem_caracteres() {
	    String razaoSocial = "A".repeat(101);
	    boolean resultado = isRazaoSocialValida(razaoSocial);
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_razao_social_for_null() {
	    String resultado = getMensagemValidacaoRazaoSocial(null);
	    assertThat(resultado, is("A razão social deve ser informada!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_razao_social_for_vazia() {
	    String resultado = getMensagemValidacaoRazaoSocial("");
	    assertThat(resultado, is("A razão social deve ser informada!"));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_minimo_quando_razao_social_tiver_menos_de_dois_caracteres() {
	    String resultado = getMensagemValidacaoRazaoSocial("A");
	    assertThat(resultado, is("A razão social deve ter no mínimo 2 caracteres!"));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_maximo_quando_razao_social_ultrapassar_cem_caracteres() {
	    String razaoSocial = "A".repeat(101);
	    String resultado = getMensagemValidacaoRazaoSocial(razaoSocial);
	    assertThat(resultado, is("A razão social deve ter no máximo 100 caracteres!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_razao_social_for_valida() {
	    String resultado = getMensagemValidacaoRazaoSocial("Minha Empresa");
	    assertThat(resultado, is(""));
	}
	
	@Test
	public void deve_retornar_true_quando_cnpj_for_valido() {
	    boolean resultado = isCnpjValido("59.197.050/0001-53");
	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_cnpj_for_invalido() {
	    boolean resultado = isCnpjValido("59.197.050/0001-54");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_cnpj_for_null() {
	    String resultado = getMensagemValidacaoCnpj(null);
	    assertThat(resultado, is("O CNPJ deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_de_invalido_quando_cnpj_for_invalido() {
	    String resultado = getMensagemValidacaoCnpj("59.197.050/0001-54");
	    assertThat(resultado, is("O CNPJ informado é inválido. Digite um CNPJ válido!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_cnpj_for_valido() {
	    String resultado = getMensagemValidacaoCnpj("59.197.050/0001-53");
	    assertThat(resultado, is(""));
	}

}
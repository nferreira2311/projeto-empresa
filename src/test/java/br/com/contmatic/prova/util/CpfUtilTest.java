package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.CpfUtil.isCpfValido;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static br.com.contmatic.prova.util.CpfUtil.getMensagemValidacaoCpf;


import org.junit.jupiter.api.Test;

public class CpfUtilTest {

	@Test
	public void deve_retornar_true_quando_cpf_for_valido_com_mascara() {
		boolean resultado = isCpfValido("397.282.460-21");
		assertThat(resultado, is(true));
	}
	
	@Test
	public void deve_retornar_true_quando_cpf_for_valido_sem_mascara() {
		boolean resultado = isCpfValido("73818059012");
		assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_false_quando_cpf_for_nulo() {
	    boolean resultado = isCpfValido(null);
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_estiver_vazio() {
	    boolean resultado = isCpfValido("");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_conter_apenas_espacos() {
	    boolean resultado = isCpfValido("   ");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_tiver_quantidade_incorreta_de_digitos() {
	    boolean resultado = isCpfValido("123456789");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_tiver_todos_os_digitos_iguais() {
	    boolean resultado = isCpfValido("111.111.111-11");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_primeiro_digito_verificador_estiver_incorreto() {
	    boolean resultado = isCpfValido("529.982.247-35");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_segundo_digito_verificador_estiver_incorreto() {
	    boolean resultado = isCpfValido("529.982.247-26");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_conter_letras() {
	    boolean resultado = isCpfValido("ABC.982.247-25");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_false_quando_cpf_tiver_mascara_incorreta() {
	    boolean resultado = isCpfValido("529.982247-25");
	    assertThat(resultado, is(false));
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cpf_for_nulo() {
	    String resultado = getMensagemValidacaoCpf(null);
	    assertThat(resultado, is("O CPF deve ser informado!"));
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cpf_estiver_vazio() {
	    String resultado = getMensagemValidacaoCpf("");
	    assertThat(resultado, is("O CPF deve ser informado!"));
	}
	
	@Test
	public void deve_retornar_mensagem_de_obrigatoriedade_quando_cpf_conter_apenas_espacos() {
	    String resultado = getMensagemValidacaoCpf("   ");
	    assertThat(resultado, is("O CPF deve ser informado!"));
	}
	
	@Test
	public void deve_retornar_mensagem_de_cpf_invalido_quando_digitos_verificadores_estiverem_incorretos() {
	    String resultado = getMensagemValidacaoCpf("529.982.247-35");
	    assertThat(resultado, is("O CPF informado é inválido. Digite um CPF válido!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_cpf_valido_com_mascara() {
	    String resultado = getMensagemValidacaoCpf("529.982.247-25");
	    assertThat(resultado, is(""));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_cpf_valido_sem_mascara() {
	    String resultado = getMensagemValidacaoCpf("52998224725");
	    assertThat(resultado, is(""));
	}
	
	@Test
	public void nao_deve_aceitar_cpf_com_menos_digitos() {
	    assertThat(CpfUtil.isCpfValido("5299822472"), is(false));
	}
	
	@Test
	public void deve_aceitar_cpf_com_primeiro_digito_verificador_zero() {
	    assertThat(CpfUtil.isCpfValido("87386301502"), is(true));
	}

}
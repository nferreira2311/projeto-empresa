package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.EnderecoUtil.isCepValido;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static br.com.contmatic.prova.util.EnderecoUtil.isLogradouroValido;
import static br.com.contmatic.prova.util.EnderecoUtil.isNumeroValido;
import static br.com.contmatic.prova.util.EnderecoUtil.isComplementoValido;
import static br.com.contmatic.prova.util.EnderecoUtil.isBairroValido;
import static br.com.contmatic.prova.util.EnderecoUtil.isCidadeValida;
import static br.com.contmatic.prova.util.EnderecoUtil.isEstadoValido;

import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoCep;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoLogradouro;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoNumero;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoComplemento;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoBairro;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoCidade;
import static br.com.contmatic.prova.util.EnderecoUtil.getMensagemValidacaoEstado;

import org.junit.jupiter.api.Test;

public class EnderecoUtilTest {

	// CEP 
	
	@Test
	public void deve_retornar_true_quando_cep_tiver_oito_digitos() {
	    boolean resultado = isCepValido("06454000");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_cep_tiver_mascara() {
	    boolean resultado = isCepValido("06454-000");
	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_cep_for_null() {
	    boolean resultado = isCepValido(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cep_for_vazio() {
	    boolean resultado = isCepValido("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cep_tiver_tamanho_invalido() {
	    boolean resultado = isCepValido("1234567");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cep_tiver_letras() {
	    boolean resultado = isCepValido("ABCDE-123");
	    assertThat(resultado, is(false));
	}
	
	// LOGRADOURO
	
	@Test
	public void deve_retornar_true_quando_logradouro_estiver_no_tamanho_maximo() {
	    String logradouro = "A".repeat(100);
	    boolean resultado = isLogradouroValido(logradouro);

	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_logradouro_ultrapassar_tamanho_maximo() {
	    String logradouro = "A".repeat(101);
	    boolean resultado = isLogradouroValido(logradouro);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_logradouro_for_null() {
	    boolean resultado = isLogradouroValido(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_logradouro_for_vazio() {
	    boolean resultado = isLogradouroValido("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_logradouro_tiver_apenas_espacos() {
	    boolean resultado = isLogradouroValido("   ");
	    assertThat(resultado, is(false));
	}
	
	// NÚMERO

	@Test
	public void deve_retornar_true_quando_numero_for_maior_que_zero() {
		boolean resultado = isNumeroValido(2);
		assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_numero_for_igual_a_um() {
	    boolean resultado = isNumeroValido(1);
	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_numero_for_zero() {
	    boolean resultado = isNumeroValido(0);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_numero_for_null() {
	    boolean resultado = isNumeroValido(null);
	    assertThat(resultado, is(false));
	}

	// COMPLEMENTO
	
	@Test
	public void deve_retornar_true_quando_complemento_for_null() {
		boolean resultado = isComplementoValido(null);
		assertThat(resultado, is(true));
	}
	
	@Test
	public void deve_retornar_true_quando_complemento_for_vazio() {
	    boolean resultado = isComplementoValido("");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_complemento_tiver_apenas_espacos() {
	    boolean resultado = isComplementoValido("   ");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_complemento_estiver_no_tamanho_maximo() {
	    String complemento = "A".repeat(50);
	    boolean resultado = isComplementoValido(complemento);
	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_complemento_ultrapassar_tamanho_maximo() {
	    String complemento = "A".repeat(51);
	    boolean resultado = isComplementoValido(complemento);
	    assertThat(resultado, is(false));
	}
	
	// BAIRRO
	
	@Test
	public void deve_retornar_true_quando_bairro_estiver_no_tamanho_maximo() {
		String bairro = "A".repeat(100);
		boolean resultado = isBairroValido(bairro);
		assertThat(resultado, is(true));
	}
	
	@Test
	public void nao_deve_retornar_true_quando_bairro_ultrapassar_tamanho_maximo() {
	    String bairro = "A".repeat(101);
	    boolean resultado = isBairroValido(bairro);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_bairro_for_null() {
	    boolean resultado = isBairroValido(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_bairro_for_vazio() {
	    boolean resultado = isBairroValido("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_bairro_tiver_apenas_espacos() {
	    boolean resultado = isBairroValido("   ");
	    assertThat(resultado, is(false));
	}
	
	// CIDADE
	
	@Test
	public void deve_retornar_true_quando_cidade_estiver_no_tamanho_maximo() {
	    String cidade = "A".repeat(100);
	    boolean resultado = isCidadeValida(cidade);

	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_cidade_ultrapassar_tamanho_maximo() {
	    String cidade = "A".repeat(101);
	    boolean resultado = isCidadeValida(cidade);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cidade_for_null() {
	    boolean resultado = isCidadeValida(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cidade_for_vazia() {
	    boolean resultado = isCidadeValida("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_cidade_tiver_apenas_espacos() {
	    boolean resultado = isCidadeValida("   ");
	    assertThat(resultado, is(false));
	}
	
	// ESTADO
	
	@Test
	public void deve_retornar_true_quando_estado_for_sigla_valida() {
	    boolean resultado = isEstadoValido("SP");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_estado_for_sigla_minuscula() {
	    boolean resultado = isEstadoValido("sp");
	    assertThat(resultado, is(true));
	}

	@Test
	public void deve_retornar_true_quando_estado_for_sigla_valida_de_outro_estado() {
	    boolean resultado = isEstadoValido("RJ");
	    assertThat(resultado, is(true));
	}

	@Test
	public void nao_deve_retornar_true_quando_estado_for_null() {
	    boolean resultado = isEstadoValido(null);
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_estado_for_vazio() {
	    boolean resultado = isEstadoValido("");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_estado_tiver_apenas_espacos() {
	    boolean resultado = isEstadoValido("   ");
	    assertThat(resultado, is(false));
	}

	@Test
	public void nao_deve_retornar_true_quando_estado_tiver_sigla_invalida() {
	    boolean resultado = isEstadoValido("XX");
	    assertThat(resultado, is(false));
	}
	
	// MENSAGEM CEP
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_cep_for_null() {
	    String resultado = getMensagemValidacaoCep(null);
	    assertThat(resultado, is("O CEP deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_cep_for_vazio() {
	    String resultado = getMensagemValidacaoCep("");
	    assertThat(resultado, is("O CEP deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_invalida_quando_cep_tiver_formato_incorreto() {
	    String resultado = getMensagemValidacaoCep("1234567");
	    assertThat(resultado, is("O CEP deve conter 8 dígitos!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_cep_for_valido() {
	    String resultado = getMensagemValidacaoCep("06454-000");
	    assertThat(resultado, is(""));
	}
	
	// MENSAGEM LOGRADOURO
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_logradouro_for_null() {
	    String resultado = getMensagemValidacaoLogradouro(null);
	    assertThat(resultado, is("O logradouro deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_logradouro_for_vazio() {
	    String resultado = getMensagemValidacaoLogradouro("");
	    assertThat(resultado, is("O logradouro deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_maximo_quando_logradouro_ultrapassar_limite() {
	    String logradouro = "A".repeat(101);
	    String resultado = getMensagemValidacaoLogradouro(logradouro);
	    assertThat(resultado, is("O logradouro deve ter no máximo 100 caracteres!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_logradouro_for_valido() {
	    String resultado = getMensagemValidacaoLogradouro("Rua das Flores");
	    assertThat(resultado, is(""));
	}
	
	// MENSAGEM NÚMERO
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_numero_for_null() {
	    String resultado = getMensagemValidacaoNumero(null);
	    assertThat(resultado, is("O número deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_invalida_quando_numero_for_zero() {
	    String resultado = getMensagemValidacaoNumero(0);
	    assertThat(resultado, is("O número deve ser maior que zero!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_numero_for_valido() {
	    String resultado = getMensagemValidacaoNumero(10);
	    assertThat(resultado, is(""));
	}
	
	// COMPLEMENTO MENSAGEM
	
	@Test
	public void deve_retornar_mensagem_vazia_quando_complemento_for_null() {
	    String resultado = getMensagemValidacaoComplemento(null);
	    assertThat(resultado, is(""));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_complemento_for_valido() {
	    String resultado = getMensagemValidacaoComplemento("Apartamento 12");
	    assertThat(resultado, is(""));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_maximo_quando_complemento_ultrapassar_limite() {
	    String complemento = "A".repeat(51);
	    String resultado = getMensagemValidacaoComplemento(complemento);
	    assertThat(resultado, is("O complemento deve ter no máximo 50 caracteres!"));
	}
	
	// BAIRRO MENSAGEM
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_bairro_for_null() {
	    String resultado = getMensagemValidacaoBairro(null);
	    assertThat(resultado, is("O bairro deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_bairro_for_vazio() {
	    String resultado = getMensagemValidacaoBairro("");
	    assertThat(resultado, is("O bairro deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_maximo_quando_bairro_ultrapassar_limite() {
	    String bairro = "A".repeat(101);
	    String resultado = getMensagemValidacaoBairro(bairro);
	    assertThat(resultado, is("O bairro deve ter no máximo 100 caracteres!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_bairro_for_valido() {
	    String resultado = getMensagemValidacaoBairro("Paulista");
	    assertThat(resultado, is(""));
	}
	
	// CIDADE MENSAGEM
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_cidade_for_null() {
	    String resultado = getMensagemValidacaoCidade(null);
	    assertThat(resultado, is("A cidade deve ser informada!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_cidade_for_vazia() {
	    String resultado = getMensagemValidacaoCidade("");
	    assertThat(resultado, is("A cidade deve ser informada!"));
	}

	@Test
	public void deve_retornar_mensagem_tamanho_maximo_quando_cidade_ultrapassar_limite() {
	    String cidade = "A".repeat(101);
	    String resultado = getMensagemValidacaoCidade(cidade);
	    assertThat(resultado, is("A cidade deve ter no máximo 100 caracteres!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_cidade_for_valida() {
	    String resultado = getMensagemValidacaoCidade("São Paulo");
	    assertThat(resultado, is(""));
	}
	
	// ESTADO MENSAGEM
	
	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_estado_for_null() {
	    String resultado = getMensagemValidacaoEstado(null);
	    assertThat(resultado, is("O Estado deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_obrigatoria_quando_estado_for_vazio() {
	    String resultado = getMensagemValidacaoEstado("");
	    assertThat(resultado, is("O Estado deve ser informado!"));
	}

	@Test
	public void deve_retornar_mensagem_invalida_quando_estado_tiver_sigla_invalida() {
	    String resultado = getMensagemValidacaoEstado("XX");
	    assertThat(resultado, is("O Estado deve corresponder a uma UF brasileira!"));
	}

	@Test
	public void deve_retornar_mensagem_vazia_quando_estado_for_valido() {
	    String resultado = getMensagemValidacaoEstado("SP");
	    assertThat(resultado, is(""));
	}

}
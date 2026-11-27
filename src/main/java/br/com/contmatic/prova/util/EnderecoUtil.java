package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.NUMERO_MINIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.SIGLAS_ESTADOS_VALIDAS;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_BAIRRO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_CIDADE_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_COMPLEMENTO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_LOGRADOURO_MAXIMO;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_BAIRRO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_BAIRRO_TAMANHO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CEP_INVALIDO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CEP_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CIDADE_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CIDADE_TAMANHO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_COMPLEMENTO_TAMANHO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_ESTADO_INVALIDO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_ESTADO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_LOGRADOURO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_LOGRADOURO_TAMANHO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_NUMERO_INVALIDO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_NUMERO_OBRIGATORIO;

import java.util.Locale;


public final class EnderecoUtil {
	
	private EnderecoUtil() {

	}

	// CEP
	
	public static boolean isCepValido(String cep) {
		if (ValidacaoUtil.isTextoInformado(cep) == false) {
		    return false;
		}
		return temFormatoCepValido(cep);
	}
	
	private static boolean temFormatoCepValido(String cep) {
		return cep.matches("[0-9]{8}") || cep.matches("[0-9]{5}-[0-9]{3}");
	}
	
	public static String getMensagemValidacaoCep(String cep) {
		if (ValidacaoUtil.isTextoInformado(cep) == false) {
		    return MENSAGEM_CEP_OBRIGATORIO;
		}
		if (isCepValido(cep) == false) {
			return MENSAGEM_CEP_INVALIDO;
		}
		return ""; 
	}

	// LOGRADOURO
	
	public static boolean isLogradouroValido(String logradouro) {
		if (ValidacaoUtil.isTextoInformado(logradouro) == false) {
		    return false;
		}
		return logradouro.length() <= TAMANHO_LOGRADOURO_MAXIMO;
	}

	public static String getMensagemValidacaoLogradouro(String logradouro) {
		if (ValidacaoUtil.isTextoInformado(logradouro) == false) {
		    return MENSAGEM_LOGRADOURO_OBRIGATORIO;
		}
		if (isLogradouroValido(logradouro) == false) {
			return MENSAGEM_LOGRADOURO_TAMANHO_MAXIMO;
		}
		return ""; 
	}
	
	
	// NÚMERO
	
	public static boolean isNumeroValido(Integer numero) {
		return numero != null && numero >= NUMERO_MINIMO;
	}
	
	public static String getMensagemValidacaoNumero(Integer numero) {
		if (numero == null) {
			return MENSAGEM_NUMERO_OBRIGATORIO;
		}
		if (isNumeroValido(numero) == false) {
			return MENSAGEM_NUMERO_INVALIDO;
		}
		return "";
	}

	// COMPLEMENTO
	
	public static boolean isComplementoValido(String complemento) {
		if (ValidacaoUtil.isTextoInformado(complemento) == false) {
		    return true; // complemento opcional
		}
		return complemento.length() <= TAMANHO_COMPLEMENTO_MAXIMO;
	}
	
	public static String getMensagemValidacaoComplemento(String complemento) {
		if (isComplementoValido(complemento) == false) {
			return MENSAGEM_COMPLEMENTO_TAMANHO_MAXIMO;
		}
		return "";
	}

	// BAIRRO
	
	public static boolean isBairroValido(String bairro) {
		if (ValidacaoUtil.isTextoInformado(bairro) == false) {
		    return false;
		}
		return bairro.length() <= TAMANHO_BAIRRO_MAXIMO;
	}

	public static String getMensagemValidacaoBairro(String bairro) {
		if (ValidacaoUtil.isTextoInformado(bairro) == false) {
		    return MENSAGEM_BAIRRO_OBRIGATORIO;
		}
		if (isBairroValido(bairro) == false) {
			return MENSAGEM_BAIRRO_TAMANHO_MAXIMO;
		}
		return "";
	}
	
	
	// CIDADE
	
	public static boolean isCidadeValida(String cidade) {
		if (ValidacaoUtil.isTextoInformado(cidade) == false) {
		    return false;
		}
		return cidade.length() <= TAMANHO_CIDADE_MAXIMO;
	}

	public static String getMensagemValidacaoCidade(String cidade) {
		if (ValidacaoUtil.isTextoInformado(cidade) == false) {
		    return MENSAGEM_CIDADE_OBRIGATORIO;
		}
		if (isCidadeValida(cidade) == false) {
			return MENSAGEM_CIDADE_TAMANHO_MAXIMO;  
		}
		return "";
	}
	
	
	// ESTADO
	
	public static boolean isEstadoValido(String estado) {
		if (ValidacaoUtil.isTextoInformado(estado) == false) {
		    return false;
		}
		return temSiglaEstadoValido(estado);
	}
	
	private static boolean temSiglaEstadoValido(String estado) {
		return estado.toUpperCase(Locale.ROOT).matches(SIGLAS_ESTADOS_VALIDAS); // faz a conversão independente da configuração de idioma do computador
	}

	public static String getMensagemValidacaoEstado(String estado) {
		if (ValidacaoUtil.isTextoInformado(estado) == false) {
		    return MENSAGEM_ESTADO_OBRIGATORIO;
		}
		if (isEstadoValido(estado) == false) {
			return MENSAGEM_ESTADO_INVALIDO;
		}
		return "";
	}

}
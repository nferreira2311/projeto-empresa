package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_TAMANHO_MAXIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_TAMANHO_MINIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_RAZAO_SOCIAL_MAXIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_RAZAO_SOCIAL_MINIMO;

public final class EmpresaUtil {
	
	private EmpresaUtil() {
		
	}

	// RAZÃO SOCIAL
	
	public static boolean isRazaoSocialValida(String razaoSocial) {
	    return ValidacaoUtil.temTamanhoValido(razaoSocial,TAMANHO_RAZAO_SOCIAL_MINIMO,TAMANHO_RAZAO_SOCIAL_MAXIMO);
	}

	public static String getMensagemValidacaoRazaoSocial(String razaoSocial) {
		if (ValidacaoUtil.isTextoInformado(razaoSocial) == false) {
			return MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA;
		}
		String mensagem = verificarTamanhoMinimoRazaoSocial(razaoSocial);
		if (mensagem.isEmpty() == false) {
			return mensagem;
		}
		return verificarTamanhoMaximoRazaoSocial(razaoSocial);
	}
		
	private static String verificarTamanhoMinimoRazaoSocial(String razaoSocial) {
		if (razaoSocial.length() < TAMANHO_RAZAO_SOCIAL_MINIMO) {
			return MENSAGEM_RAZAO_SOCIAL_TAMANHO_MINIMO;
		}
		return "";
	}
		
	private static String verificarTamanhoMaximoRazaoSocial(String razaoSocial) {
		if (razaoSocial.length() > TAMANHO_RAZAO_SOCIAL_MAXIMO) {
			return MENSAGEM_RAZAO_SOCIAL_TAMANHO_MAXIMO;
		}
		return "";
	}
		
	// CNPJ
	
	public static boolean isCnpjValido(String cnpj) {
		return CnpjUtil.isCnpjValido(cnpj);
	}

	public static String getMensagemValidacaoCnpj(String cnpj) {
	    return CnpjUtil.getMensagemValidacaoCnpj(cnpj);
	}

}
package br.com.contmatic.prova.model;

import java.util.Objects;
import java.util.Locale;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_LOGRADOURO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_NUMERO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_COMPLEMENTO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_BAIRRO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_CIDADE;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_ESTADO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.CAMPO_CEP;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_LOGRADOURO_MINIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_LOGRADOURO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_COMPLEMENTO_MINIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_COMPLEMENTO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_BAIRRO_MINIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_BAIRRO_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_CIDADE_MINIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.TAMANHO_CIDADE_MAXIMO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.SIGLAS_ESTADOS_VALIDAS;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.FORMATO_CEP;

import static br.com.contmatic.prova.util.ValidacaoUtil.isNotNull;
import static br.com.contmatic.prova.util.ValidacaoUtil.isNotBlank;
import static br.com.contmatic.prova.util.ValidacaoUtil.hasValidLength;
import static br.com.contmatic.prova.util.ValidacaoUtil.isPositive;
import static br.com.contmatic.prova.util.ValidacaoUtil.isRegexValid;

public class Endereco extends Auditoria {
	
	private String logradouro;
	
	private Integer numero; 
	
	private String complemento;
	
	private String bairro;
	
	private String cidade;
	
	private String estado;
	
	private String cep;
	
	
	public String getLogradouro() {
		return logradouro;
	}
	public void setLogradouro(String logradouro) {
		isNotNull(logradouro, CAMPO_LOGRADOURO);
		isNotBlank(logradouro, CAMPO_LOGRADOURO);
		hasValidLength(logradouro, TAMANHO_LOGRADOURO_MINIMO, TAMANHO_LOGRADOURO_MAXIMO, CAMPO_LOGRADOURO);
		this.logradouro = logradouro;
	}
	
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		isPositive(numero, CAMPO_NUMERO);
		isNotNull(numero, CAMPO_NUMERO);
		this.numero = numero;
	}
	
	public String getComplemento() {
		return complemento;
	}
	public void setComplemento(String complemento) {
		hasValidLength(complemento, TAMANHO_COMPLEMENTO_MINIMO, TAMANHO_COMPLEMENTO_MAXIMO, CAMPO_COMPLEMENTO);
		this.complemento = complemento;
	}
	
	public String getBairro() {
		return  bairro;
	}
	public void setBairro(String bairro) {
		isNotNull(bairro, CAMPO_BAIRRO);
		isNotBlank(bairro, CAMPO_BAIRRO);
		hasValidLength(bairro, TAMANHO_BAIRRO_MINIMO, TAMANHO_BAIRRO_MAXIMO, CAMPO_BAIRRO);
		this.bairro = bairro;
	}
	
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		isNotNull(cidade, CAMPO_CIDADE);
		isNotBlank(cidade, CAMPO_CIDADE);
		hasValidLength(cidade, TAMANHO_CIDADE_MINIMO, TAMANHO_CIDADE_MAXIMO, CAMPO_CIDADE);
		this.cidade = cidade;
	}
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		isNotNull(estado, CAMPO_ESTADO);
		isNotBlank(estado, CAMPO_ESTADO);
		isRegexValid(estado.toUpperCase(Locale.ROOT), SIGLAS_ESTADOS_VALIDAS, CAMPO_ESTADO);
		this.estado = estado;
	}
	
	public String getCep() {
		return cep;
	}
	public void setCep(String cep) {
		isNotNull(cep, CAMPO_CEP);
		isNotBlank(cep, CAMPO_CEP);
		isRegexValid(cep, FORMATO_CEP, CAMPO_CEP);
		this.cep = cep;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		
		Endereco outroEndereco = (Endereco) obj;
		return Objects.equals(cep, outroEndereco.cep) && Objects.equals(numero, outroEndereco.numero) &&
				Objects.equals(logradouro, outroEndereco.logradouro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cep, numero, logradouro);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Endereço: [");
		builder.append("Logradouro: ").append(logradouro);
		builder.append(", Número: ").append(numero);
		builder.append(", Complemento: ").append(complemento);
		builder.append(", Bairro: ").append(bairro);
		builder.append(", Cidade: ").append(cidade);
		builder.append(", Estado: ").append(estado);
		builder.append(", Cep: ").append(cep);
		builder.append("]");
		return builder.toString();
	}

}
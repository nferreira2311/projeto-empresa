package br.com.contmatic.prova.model;

import java.util.Objects;
import java.util.Locale;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.*;
import static br.com.contmatic.prova.util.ValidacaoUtil.*;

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
		isNotNull(logradouro, "logradouro");
		isNotBlank(logradouro, "logradouro");
		hasValidLength(logradouro, TAMANHO_LOGRADOURO_MINIMO, TAMANHO_LOGRADOURO_MAXIMO, "logradouro");
		this.logradouro = logradouro;
	}
	
	
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		isPositive(numero, "numero");
		this.numero = numero;
	}
	
	
	public String getComplemento() {
		return complemento;
	}
	public void setComplemento(String complemento) {
		hasValidLength(complemento, 0, TAMANHO_COMPLEMENTO_MAXIMO, "complemento");
		this.complemento = complemento;
	}
	
	
	public String getBairro() {
		return  bairro;
	}
	public void setBairro(String bairro) {
		isNotNull(bairro, "bairro");
		isNotBlank(bairro, "bairro");
		hasValidLength(bairro, TAMANHO_BAIRRO_MINIMO, TAMANHO_BAIRRO_MAXIMO, "bairro");
		this.bairro = bairro;
	}
	
	
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		isNotNull(cidade, "cidade");
		isNotBlank(cidade, "cidade");
		hasValidLength(cidade, TAMANHO_CIDADE_MINIMO, TAMANHO_CIDADE_MAXIMO, "cidade");
		this.cidade = cidade;
	}
	
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		isNotNull(estado, "estado");
		isNotBlank(estado, "estado");
		isRegexValid(estado.toUpperCase(Locale.ROOT), SIGLAS_ESTADOS_VALIDAS, "estado");
		this.estado = estado;
	}
	
	
	public String getCep() {
		return cep;
	}
	public void setCep(String cep) {
		isNotNull(cep, "cep");
		isNotBlank(cep, "cep");
		isRegexValid(cep, FORMATO_CEP, "cep");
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
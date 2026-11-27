package br.com.contmatic.prova.model;

import java.util.Objects;

public class Endereco {

	// ATRIBUTOS 
	
	private String logradouro;
	
	private Integer numero; // permite representar um valor nulo (int não).
	
	private String complemento;
	
	private String bairro;
	
	private String cidade;
	
	private String estado;
	
	private String cep;
	
	private Auditoria auditoria;
	
	
	// GETTERS e SETTERS
	
	public String getLogradouro() {
		return logradouro;
	}
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	
	
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	
	
	public String getComplemento() {
		return complemento;
	}
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	
	
	public String getBairro() {
		return  bairro;
	}
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	
	
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	
	public String getCep() {
		return cep;
	}
	public void setCep(String cep) {
		this.cep = cep;
	}

	
	public Auditoria getAuditoria() {
		return auditoria;
	}
	public void setAuditoria(Auditoria auditoria) {
		this.auditoria = auditoria;
	}
	

	// EQUALS
	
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
	
	// HASHCODE
	
	@Override
	public int hashCode() {
		return Objects.hash(cep, numero, logradouro);
	}
	
	// TOSTRING
	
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
		builder.append(", Auditoria: ").append(auditoria);
		builder.append("]");
		
		return builder.toString();
	}

}
package br.com.contmatic.prova.model;

import java.util.Objects;
import java.util.List;

import static br.com.contmatic.prova.constantes.ContatoConstantes.*;
import static br.com.contmatic.prova.util.ValidacaoUtil.*;

public class Contato extends Auditoria {
	
	
	private String nome;
	
	private String email;
	
	private List<Telefone> telefones;
	
	private String cargo;
	
	
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		isNotNull(nome, "nome");
		isNotBlank(nome, "nome");
		hasValidLength(nome, TAMANHO_NOME_MINIMO, TAMANHO_NOME_MAXIMO, "nome");
		this.nome = nome;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		isNotNull(email, "email");
		isNotBlank(email, "email");
		hasValidLength(email, TAMANHO_EMAIL_MINIMO, TAMANHO_EMAIL_MAXIMO, "email");
		isRegexValid(email, FORMATO_EMAIL, "email");
		this.email = email;
	}
	
	public List<Telefone> getTelefones() {
	    return telefones;
	}
	
	public void setTelefones(List<Telefone> telefones) {
	    isNotNull(telefones, "telefones");
	    this.telefones = telefones;
	}
	
	public String getCargo() {
		return cargo;
	}
	
	public void setCargo(String cargo) {
		isNotNull(cargo, "cargo");
		isNotBlank(cargo, "cargo");
		hasValidLength(cargo, TAMANHO_CARGO_MINIMO, TAMANHO_CARGO_MAXIMO, "cargo");
		this.cargo = cargo;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj ) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Contato outroContato = (Contato) obj;
		return email != null && email.equals(outroContato.email);
		        
	} 
	
	
	@Override
	public int hashCode() {
		return Objects.hash(email);
	}
	
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		
		builder.append("Contato: [");
		builder.append("Nome: ").append(nome);
		builder.append(", Email: ").append(email);
		builder.append(", Telefones: ").append(telefones);
		builder.append(", Cargo: ").append(cargo);
		builder.append("]");
		
		return builder.toString();
	}

}
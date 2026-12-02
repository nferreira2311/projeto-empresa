package br.com.contmatic.prova.model;

import java.util.Objects;
import java.util.List;

import static br.com.contmatic.prova.util.ValidacaoUtil.*;

public class Contato extends Auditoria {
	
	private static final int TAMANHO_NOME_MINIMO = 2;
	
	private static final int TAMANHO_NOME_MAXIMO = 100;

	private static final int TAMANHO_EMAIL_MINIMO = 6;
	
	private static final int TAMANHO_EMAIL_MAXIMO = 100;

	private static final String FORMATO_EMAIL = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

	private static final int TAMANHO_CARGO_MINIMO = 2;
	
	private static final int TAMANHO_CARGO_MAXIMO = 50;
	
	private static final String CAMPO_NOME = "nome";
	
	private static final String CAMPO_EMAIL = "email";
	
	private static final String CAMPO_CARGO = "cargo";

	private String nome;
	
	private String email;
	
	private List<Telefone> telefones;
	
	private String cargo;
	
	
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		isNotNull(nome, CAMPO_NOME);
		isNotBlank(nome, CAMPO_NOME);
		hasValidLength(nome, TAMANHO_NOME_MINIMO, TAMANHO_NOME_MAXIMO, CAMPO_NOME);
		this.nome = nome;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		isNotNull(email, CAMPO_EMAIL);
		isNotBlank(email, CAMPO_EMAIL);
		hasValidLength(email, TAMANHO_EMAIL_MINIMO, TAMANHO_EMAIL_MAXIMO, CAMPO_EMAIL);
		isRegexValid(email, FORMATO_EMAIL, CAMPO_EMAIL);
		this.email = email;
	}
	
	public List<Telefone> getTelefones() {
	    return telefones;
	}
	
	public void setTelefones(List<Telefone> telefones) { 
	    isNotNull(telefones, "telefones");
	    isNotEmpty(telefones, "telefones");
	    this.telefones = telefones;
	}
	
	public String getCargo() { 
		return cargo;
	}
	
	public void setCargo(String cargo) {
		isNotNull(cargo, CAMPO_CARGO);
		isNotBlank(cargo, CAMPO_CARGO);
		hasValidLength(cargo, TAMANHO_CARGO_MINIMO, TAMANHO_CARGO_MAXIMO, CAMPO_CARGO);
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
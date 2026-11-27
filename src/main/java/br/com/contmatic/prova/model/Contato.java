package br.com.contmatic.prova.model;

import java.util.Objects;

public class Contato {

	// Atributos
	
	private String nome;
	
	private String email;
	
	private String telefone;
	
	private String cargo;
	
	private Auditoria auditoria;
	
	//GETTERS e SETTERS
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getTelefone() {
		return telefone;
	}
	
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
	public String getCargo() {
		return cargo;
	}
	
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public Auditoria getAuditoria() {
		return auditoria;
	}
	
	public void setAuditoria(Auditoria auditoria) {
		this.auditoria = auditoria;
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
		builder.append(", Telefone: ").append(telefone);
		builder.append(", Cargo: ").append(cargo);
		builder.append(", Auditoria:").append(auditoria);
		builder.append("]");
		
		return builder.toString();
	}

}
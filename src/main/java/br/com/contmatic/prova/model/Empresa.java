package br.com.contmatic.prova.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Empresa {

	
	private String cnpj;
	
	private String razaoSocial;
	
	private String nomeFantasia;
	
	private LocalDate dataAbertura;
	
	private BigDecimal capitalSocial;
	
	private Boolean ativa;
	
	private List<Contato> contatos;
	
	private Auditoria auditoria; 
	
	
	public Empresa() { // construtor vazio
		
	}
	
	public Empresa(String cnpj) { // construtor recebendo cnpj
		this.cnpj = cnpj;
	}
	
	public Empresa(String cnpj, String razaoSocial) { // construtor recebendo cnpj e razao social
		this.cnpj = cnpj;
		this.razaoSocial = razaoSocial;
	}
	
	// GETTERS e SETTERS
	
	public String getCnpj() {
		return cnpj;
	}
	
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	
	public String getRazaoSocial() {
		return razaoSocial;
	}
	
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}
	
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	
	public LocalDate getDataAbertura() {
		return dataAbertura;
	}
	
	public void setDataAbertura(LocalDate dataAbertura) {
		this.dataAbertura = dataAbertura;
	}
	
	public BigDecimal getCapitalSocial() {
		return capitalSocial;
	}
	
	public void setCapitalSocial(BigDecimal capitalSocial) {
		this.capitalSocial = capitalSocial;
	}
	
	public Boolean getAtiva() {
		return ativa; 
	}
	
	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
	}
	
	public List<Contato> getContatos() {
		return contatos;
	}
	
	public void setContatos(List<Contato> contatos) {
		this.contatos = contatos;
	}
	
	public Auditoria getAuditoria() {
		return auditoria;
	}
	
	public void setAuditoria(Auditoria auditoria) {
		this.auditoria = auditoria;
	}
	
	
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) { 
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Empresa outraEmpresa = (Empresa) obj; 
		return cnpj != null && cnpj.equals(outraEmpresa.cnpj);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(cnpj);
	}
	
	@Override
	public String toString() {
		
		StringBuilder builder = new StringBuilder();
		
		builder.append("Empresa: [");
		builder.append("Cnpj: ").append(cnpj);
		builder.append(", Razão Social: ").append(razaoSocial);
		builder.append(", Nome Fantasia: ").append(nomeFantasia);
		builder.append(", Data de Abertura: ").append(dataAbertura);
		builder.append(", Capital Social: ").append(capitalSocial);
		builder.append(", Ativa: ").append(ativa);
		builder.append(", Contatos: ").append(contatos);
		builder.append(", Auditoria: ").append(auditoria);
		builder.append("]");
				
		return builder.toString();
	}
	
	
	

}
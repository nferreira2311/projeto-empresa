package br.com.contmatic.prova.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import static br.com.contmatic.prova.util.ValidacaoUtil.isNotNull;
import static br.com.contmatic.prova.util.ValidacaoUtil.isNotBlank;
import static br.com.contmatic.prova.util.ValidacaoUtil.hasValidLength;
import static br.com.contmatic.prova.util.ValidacaoUtil.isPositive;
import static br.com.contmatic.prova.util.ValidacaoUtil.isNotEmpty;
import static br.com.contmatic.prova.util.ValidacaoUtil.isDateToday;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.CAMPO_NOME_FANTASIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.CAMPO_RAZAO_SOCIAL;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_NOME_FANTASIA_MAXIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_NOME_FANTASIA_MINIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_RAZAO_SOCIAL_MAXIMO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_RAZAO_SOCIAL_MINIMO;

import static br.com.contmatic.prova.util.CnpjUtil.validateCnpj;

public class Empresa extends Auditoria { 
	
	private String cnpj;
	
	private String razaoSocial;
	
	private String nomeFantasia;
	
	private LocalDate dataAbertura;
	
	private BigDecimal capitalSocial;
	
	private Boolean ativa;
	
	private List<Contato> contatos;
	
	
	public Empresa() { 
	}
	
	public Empresa(String cnpj) { 
		this.cnpj = cnpj;
	}
	
	public Empresa(String cnpj, String razaoSocial) { 
		this.cnpj = cnpj;
		this.razaoSocial = razaoSocial;
	}
	
	public String getCnpj() {
		return cnpj;
	}
	
	public void setCnpj(String cnpj) { 
		isNotNull(cnpj, "cnpj");
		isNotBlank(cnpj, "cnpj");
		validateCnpj(cnpj);
		this.cnpj = cnpj;
	}
	
	public String getRazaoSocial() {
		return razaoSocial;
	}
	
	public void setRazaoSocial(String razaoSocial) {
		isNotNull(razaoSocial, CAMPO_RAZAO_SOCIAL);
		isNotBlank(razaoSocial, CAMPO_RAZAO_SOCIAL);
		hasValidLength(razaoSocial, TAMANHO_RAZAO_SOCIAL_MINIMO, TAMANHO_RAZAO_SOCIAL_MAXIMO, CAMPO_RAZAO_SOCIAL);
		this.razaoSocial = razaoSocial;
	}
	
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	
	public void setNomeFantasia(String nomeFantasia) {
		isNotNull(nomeFantasia, CAMPO_NOME_FANTASIA);
		isNotBlank(nomeFantasia, CAMPO_NOME_FANTASIA);
		hasValidLength(nomeFantasia, TAMANHO_NOME_FANTASIA_MINIMO, TAMANHO_NOME_FANTASIA_MAXIMO, CAMPO_NOME_FANTASIA);
		this.nomeFantasia = nomeFantasia;
	}
	
	public LocalDate getDataAbertura() {
		return dataAbertura;
	}
	
	public void setDataAbertura(LocalDate dataAbertura) {
		isNotNull(dataAbertura, "dataAbertura");
		isDateToday(dataAbertura, "dataAbertura");
		this.dataAbertura = dataAbertura;
	}
	
	public BigDecimal getCapitalSocial() {
		return capitalSocial;
	}
	
	public void setCapitalSocial(BigDecimal capitalSocial) {
		isPositive(capitalSocial, "capitalSocial");
		isNotNull(capitalSocial, "capitalSocial");
		this.capitalSocial = capitalSocial;
	}
	
	public Boolean getAtiva() {
		return ativa; 
	}
	
	public void setAtiva(Boolean ativa) {
		isNotNull(ativa, "ativa");
		this.ativa = ativa;
	}
	
	public List<Contato> getContatos() {
		return contatos;
	}
	
	public void setContatos(List<Contato> contatos) {
		isNotNull(contatos, "contatos");
		isNotEmpty(contatos, "contatos");
		this.contatos = contatos;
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
		builder.append("]");	
		return builder.toString();
	}

}
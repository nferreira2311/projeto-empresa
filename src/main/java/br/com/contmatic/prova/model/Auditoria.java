package br.com.contmatic.prova.model;

import java.time.LocalDateTime;
import java.util.Objects;

import static br.com.contmatic.prova.constantes.AuditoriaConstantes.CAMPO_USUARIO_CRIACAO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.CAMPO_DATA_HORA_CRIACAO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.CAMPO_IP_CRIACAO;

import static br.com.contmatic.prova.util.ValidacaoUtil.isNotNull;
import static br.com.contmatic.prova.util.ValidacaoUtil.isNotBlank;

public abstract class Auditoria {

	
	private String usuarioCriacao;
	
	private String usuarioAlteracao;
	
	private LocalDateTime dataHoraCriacao;
	
	private LocalDateTime dataHoraAlteracao;
	
	private String ipCriacao;
	
	private String ipAlteracao;
	

	public String getUsuarioCriacao() {
		return usuarioCriacao;
	}
	
	public void setUsuarioCriacao(String usuarioCriacao) {
		isNotNull(usuarioCriacao, CAMPO_USUARIO_CRIACAO);
		isNotBlank(usuarioCriacao, CAMPO_USUARIO_CRIACAO);
		this.usuarioCriacao = usuarioCriacao;
	}
	
	
	public String getUsuarioAlteracao() {
		return usuarioAlteracao;
	}
	
	public void setUsuarioAlteracao(String usuarioAlteracao) {
		this.usuarioAlteracao = usuarioAlteracao;
	}
	
	
	public LocalDateTime getDataHoraCriacao() {
		return dataHoraCriacao;
	}
	
	public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
		isNotNull(dataHoraCriacao, CAMPO_DATA_HORA_CRIACAO);
		this.dataHoraCriacao = dataHoraCriacao;
	}
	
	
	public LocalDateTime getDataHoraAlteracao() {
		return dataHoraAlteracao;
	}
	
	public void setDataHoraAlteracao(LocalDateTime dataHoraAlteracao) {
		this.dataHoraAlteracao = dataHoraAlteracao;
	}
	
	
	public String getIpCriacao() {
		return ipCriacao;
	}
	
	public void setIpCriacao(String ipCriacao) {
		isNotNull(ipCriacao, CAMPO_IP_CRIACAO);
		isNotBlank(ipCriacao, CAMPO_IP_CRIACAO);
		this.ipCriacao = ipCriacao;
	}
	
	
	public String getIpAlteracao() {
		return ipAlteracao;
	}
	
	public void setIpAlteracao(String ipAlteracao) {
		this.ipAlteracao = ipAlteracao;
	}

	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Auditoria outraAuditoria = (Auditoria) obj;
		return Objects.equals(usuarioCriacao, outraAuditoria.usuarioCriacao) && Objects.equals(usuarioAlteracao, outraAuditoria.usuarioAlteracao)
				&& Objects.equals(dataHoraCriacao, outraAuditoria.dataHoraCriacao) && Objects.equals(dataHoraAlteracao, outraAuditoria.dataHoraAlteracao)
				&& Objects.equals(ipCriacao, outraAuditoria.ipCriacao) && Objects.equals(ipAlteracao, outraAuditoria.ipAlteracao);
	}
	

	@Override
	public int hashCode() {
		return Objects.hash(usuarioCriacao, usuarioAlteracao, dataHoraCriacao, dataHoraAlteracao, ipCriacao, ipAlteracao);
	}
	
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Auditoria: [");
		builder.append("Usuário de criação: ").append(usuarioCriacao);
		builder.append(", Usuário de alteração: ").append(usuarioAlteracao);
		builder.append(", Data e hora de criação: ").append(dataHoraCriacao);
		builder.append(", Data e hora de alteração: ").append(dataHoraAlteracao);
		builder.append(", IP de criação: ").append(ipCriacao);
		builder.append(", IP de alteração: ").append(ipAlteracao);
		builder.append("]");
		return builder.toString();
	}

}
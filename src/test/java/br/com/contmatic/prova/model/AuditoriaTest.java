package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.containsString;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Timeout;

import org.junit.jupiter.api.Disabled;
import static org.hamcrest.Matchers.nullValue;


public class AuditoriaTest {

	@Test
	@Timeout(value = 5, unit = TimeUnit.SECONDS) // o teste terá até 5 segundos para terminar
	public void deve_criar_uma_instancia_com_construtor_vazio() {
	    Auditoria auditoria = new Auditoria();
	    assertThat(auditoria, is(notNullValue()));
	}
	
	@Test
	@Disabled("Teste reservado para execução futura.") // aparecerá como desabilitado e não como falha
	public void deve_armazenar_usuario_criacao_nulo() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setUsuarioCriacao(null);
	    assertThat(auditoria.getUsuarioCriacao(), is(nullValue()));
	}
	
	@Test
	public void deve_armazenar_usuario_criacao() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setUsuarioCriacao("admin");
	    assertThat(auditoria.getUsuarioCriacao(), is("admin"));
	}

	@Test
	public void deve_armazenar_usuario_alteracao() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setUsuarioAlteracao("usuario1");
	    assertThat(auditoria.getUsuarioAlteracao(), is("usuario1"));
	}

	@Test
	public void deve_armazenar_data_hora_criacao() {
	    Auditoria auditoria = new Auditoria();
	    LocalDateTime data = LocalDateTime.of(2026, 01, 01, 10, 30);
	    auditoria.setDataHoraCriacao(data);
	    assertThat(auditoria.getDataHoraCriacao(), is(data));
	}

	@Test
	public void deve_armazenar_data_hora_alteracao() {
	    Auditoria auditoria = new Auditoria();
	    LocalDateTime data = LocalDateTime.of(2026, 01, 01, 11, 30);
	    auditoria.setDataHoraAlteracao(data);
	    assertThat(auditoria.getDataHoraAlteracao(), is(data));
	}

	@Test
	public void deve_armazenar_ip_criacao() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setIpCriacao("192.168.0.1");
	    assertThat(auditoria.getIpCriacao(), is("192.168.0.1"));
	}

	@Test
	public void deve_armazenar_ip_alteracao() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setIpAlteracao("192.168.0.2");
	    assertThat(auditoria.getIpAlteracao(), is("192.168.0.2"));
	}

	@Test
	public void deve_retornar_true_quando_comparar_o_mesmo_objeto() {
	    Auditoria auditoria = new Auditoria();
	    assertThat(auditoria.equals(auditoria), is(true));
	}

	@Test
	public void deve_retornar_false_quando_comparar_com_null() {
	    Auditoria auditoria = new Auditoria();
	    assertThat(auditoria.equals(null), is(false));
	}

	@Test
	public void deve_retornar_false_quando_comparar_com_objeto_de_outro_tipo() {
	    Auditoria auditoria = new Auditoria();
	    Object outroObjeto = "Auditoria";
	    assertThat(auditoria.equals(outroObjeto), is(false)); // estava dando problema do modo antigo
	}
	
	@Test
	public void deve_retornar_true_quando_auditorias_possuirem_mesmos_dados() {
	    Auditoria auditoria1 = new Auditoria();
	    auditoria1.setUsuarioCriacao("admin");
	    auditoria1.setUsuarioAlteracao("usuario1");
	    auditoria1.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
	    auditoria1.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
	    auditoria1.setIpCriacao("192.168.0.1");
	    auditoria1.setIpAlteracao("192.168.0.2");

	    Auditoria auditoria2 = new Auditoria();
	    auditoria2.setUsuarioCriacao("admin");
	    auditoria2.setUsuarioAlteracao("usuario1");
	    auditoria2.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
	    auditoria2.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
	    auditoria2.setIpCriacao("192.168.0.1");
	    auditoria2.setIpAlteracao("192.168.0.2");

	    assertThat(auditoria1.equals(auditoria2), is(true));
	}
	
	@Test
	public void deve_retornar_false_quando_auditorias_possuirem_usuarios_de_criacao_diferentes() {
	    Auditoria auditoria1 = new Auditoria();
	    auditoria1.setUsuarioCriacao("admin");
	    Auditoria auditoria2 = new Auditoria();
	    auditoria2.setUsuarioCriacao("usuario1"); 
	    assertThat(auditoria1.equals(auditoria2), is(false));
	}
	
	@Test
	public void deve_retornar_mesmo_hash_code_para_auditorias_iguais() {
	    Auditoria auditoria1 = new Auditoria();
	    auditoria1.setUsuarioCriacao("admin");
	    auditoria1.setUsuarioAlteracao("usuario1");
	    auditoria1.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
	    auditoria1.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
	    auditoria1.setIpCriacao("192.168.0.1");
	    auditoria1.setIpAlteracao("192.168.0.2");

	    Auditoria auditoria2 = new Auditoria();
	    auditoria2.setUsuarioCriacao("admin");
	    auditoria2.setUsuarioAlteracao("usuario1");
	    auditoria2.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
	    auditoria2.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
	    auditoria2.setIpCriacao("192.168.0.1");
	    auditoria2.setIpAlteracao("192.168.0.2");

	    assertThat(auditoria1.hashCode(), is(auditoria2.hashCode()));
	}
	
	@Test
	public void deve_conter_atributos_no_to_string() {
	    Auditoria auditoria = new Auditoria();
	    auditoria.setUsuarioCriacao("admin");
	    auditoria.setUsuarioAlteracao("usuario1");
	    auditoria.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
	    auditoria.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
	    auditoria.setIpCriacao("192.168.0.1");
	    auditoria.setIpAlteracao("192.168.0.2");

	    String resultado = auditoria.toString();

	    assertThat(resultado, containsString("admin"));
	    assertThat(resultado, containsString("usuario1"));
	    assertThat(resultado, containsString("192.168.0.1"));
	    assertThat(resultado, containsString("192.168.0.2"));
	    assertThat(resultado, containsString("2026"));
	}

}
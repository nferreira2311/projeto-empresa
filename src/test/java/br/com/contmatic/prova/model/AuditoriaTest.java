package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.containsString;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Timeout;

public class AuditoriaTest {

    private Auditoria auditoria;

    @BeforeEach
    void setUp() {
        auditoria = new AuditoriaConcreta();
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS) 
    void deve_criar_uma_instancia_com_construtor_vazio() {
        assertThat(auditoria, is(notNullValue()));
    }

    @Test
    void deve_armazenar_usuario_criacao() {
        auditoria.setUsuarioCriacao("admin");
        assertThat(auditoria.getUsuarioCriacao(), is("admin"));
    }

    @Test
    void deve_armazenar_usuario_alteracao() {
        auditoria.setUsuarioAlteracao("usuario1");
        assertThat(auditoria.getUsuarioAlteracao(), is("usuario1"));
    }

    @Test
    void deve_armazenar_data_hora_criacao() {
        LocalDateTime data = LocalDateTime.of(2026, 01, 01, 10, 30);
        auditoria.setDataHoraCriacao(data);
        assertThat(auditoria.getDataHoraCriacao(), is(data));
    }

    @Test
    void deve_armazenar_data_hora_alteracao() {
        LocalDateTime data = LocalDateTime.of(2026, 01, 01, 11, 30);
        auditoria.setDataHoraAlteracao(data);
        assertThat(auditoria.getDataHoraAlteracao(), is(data));
    }

    @Test
    void deve_armazenar_ip_criacao() {
        auditoria.setIpCriacao("192.168.0.1");
        assertThat(auditoria.getIpCriacao(), is("192.168.0.1"));
    }

    @Test
    void deve_armazenar_ip_alteracao() {
        auditoria.setIpAlteracao("192.168.0.2");
        assertThat(auditoria.getIpAlteracao(), is("192.168.0.2"));
    }

    // equals

    @Test
    void deve_retornar_true_quando_comparar_mesmo_objeto() {
        assertThat(auditoria.equals(auditoria), is(true));
    }

    @Test
    void deve_retornar_false_quando_comparar_com_null() {
        assertThat(auditoria.equals(null), is(false));
    }

    @Test
    void deve_retornar_false_quando_comparar_com_objeto_de_outro_tipo() {
        Object outroObjeto = "Auditoria";
        assertThat(auditoria.equals(outroObjeto), is(false)); 
    }

    @Test
    void deve_retornar_true_quando_auditorias_possuirem_mesmos_dados() {
        Auditoria auditoria1 = new AuditoriaConcreta();
        auditoria1.setUsuarioCriacao("admin");
        auditoria1.setUsuarioAlteracao("usuario1");
        auditoria1.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
        auditoria1.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
        auditoria1.setIpCriacao("192.168.0.1");
        auditoria1.setIpAlteracao("192.168.0.2");
        Auditoria auditoria2 = new AuditoriaConcreta();
        auditoria2.setUsuarioCriacao("admin");
        auditoria2.setUsuarioAlteracao("usuario1");
        auditoria2.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
        auditoria2.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
        auditoria2.setIpCriacao("192.168.0.1");
        auditoria2.setIpAlteracao("192.168.0.2");
        assertThat(auditoria1.equals(auditoria2), is(true));
    }

    @Test
    void deve_retornar_false_quando_auditorias_possuirem_usuarios_de_criacao_diferentes() {
        Auditoria auditoria1 = new AuditoriaConcreta();
        auditoria1.setUsuarioCriacao("admin");
        Auditoria auditoria2 = new AuditoriaConcreta();
        auditoria2.setUsuarioCriacao("usuario1"); 
        assertThat(auditoria1.equals(auditoria2), is(false));
    }

    @Test
    void deve_retornar_mesmo_hash_code_para_auditorias_iguais() {
        Auditoria auditoria1 = new AuditoriaConcreta();
        auditoria1.setUsuarioCriacao("admin");
        auditoria1.setUsuarioAlteracao("usuario1");
        auditoria1.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
        auditoria1.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
        auditoria1.setIpCriacao("192.168.0.1");
        auditoria1.setIpAlteracao("192.168.0.2");
        Auditoria auditoria2 = new AuditoriaConcreta();
        auditoria2.setUsuarioCriacao("admin");
        auditoria2.setUsuarioAlteracao("usuario1");
        auditoria2.setDataHoraCriacao(LocalDateTime.of(2026, 01, 01, 10, 30));
        auditoria2.setDataHoraAlteracao(LocalDateTime.of(2026, 01, 01, 11, 30));
        auditoria2.setIpCriacao("192.168.0.1");
        auditoria2.setIpAlteracao("192.168.0.2");
        assertThat(auditoria1.hashCode(), is(auditoria2.hashCode()));
    }

    @Test
    void deve_conter_atributos_no_to_string() {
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

    private static class AuditoriaConcreta extends Auditoria {
    }

}
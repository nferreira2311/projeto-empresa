package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.util.ValidacaoUtil.*;

import java.util.Objects;

public class Telefone extends Auditoria {
	
	private static final int TAMANHO_DDD = 2;
	
	private static final int TAMANHO_NUMERO_MINIMO = 8;
	
	private static final int TAMANHO_NUMERO_MAXIMO = 9;

	private static final String FORMATO_DDD = "\\d{2}";
	
	private static final String FORMATO_NUMERO = "\\d{8,9}";
	
	private static final String CAMPO_DDD = "ddd";
	
	private static final String CAMPO_NUMERO = "numero";

    private String ddd;

    private String numero;

    
    public Telefone() {
    }

    public Telefone(String ddd, String numero) {
        this.ddd = ddd;
        this.numero = numero;
    }
    
    
    public String getDdd() {
        return ddd;
    }
    
    public void setDdd(String ddd) {
        isNotBlank(ddd, CAMPO_DDD);
        hasValidLength(ddd, TAMANHO_DDD, TAMANHO_DDD, CAMPO_DDD);
        isRegexValid(ddd, FORMATO_DDD, CAMPO_DDD);
        this.ddd = ddd;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        isNotBlank(numero, CAMPO_NUMERO);
        hasValidLength(numero, TAMANHO_NUMERO_MINIMO, TAMANHO_NUMERO_MAXIMO, CAMPO_NUMERO);
        isRegexValid(numero, FORMATO_NUMERO, CAMPO_NUMERO);
        this.numero = numero;
    }
    
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (objeto == null || getClass() != objeto.getClass()) {
            return false;
        }
        Telefone telefone = (Telefone) objeto;
        return Objects.equals(ddd, telefone.ddd) && Objects.equals(numero, telefone.numero);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(ddd, numero);
    }
    
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Telefone: [");
        builder.append("DDD: ").append(ddd);
        builder.append(", Número: ").append(numero);
        builder.append("]");
        return builder.toString();
    }

}
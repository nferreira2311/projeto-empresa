package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.TelefoneConstantes.*;
import static br.com.contmatic.prova.util.ValidacaoUtil.*;

import java.util.Objects;

public class Telefone extends Auditoria {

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
        isNotBlank(ddd, "ddd");
        hasValidLength(ddd, TAMANHO_DDD, TAMANHO_DDD, "ddd");
        isRegexValid(ddd, FORMATO_DDD, "ddd");
        this.ddd = ddd;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        isNotBlank(numero, "numero");
        hasValidLength(numero, TAMANHO_NUMERO_MINIMO, TAMANHO_NUMERO_MAXIMO, "numero");
        isRegexValid(numero, FORMATO_NUMERO, "numero");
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

        builder.append("Telefone [ddd=");
        builder.append(ddd);
        builder.append(", numero=");
        builder.append(numero);
        builder.append("]");

        return builder.toString();
    }

}
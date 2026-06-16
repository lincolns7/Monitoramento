/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.monitoramento.pecas.model;

/**
 *
 * @author TI Paraná
 */
public class FerramentasBean {
    private int id;
    private String nome;
    private int horasUso;
    private int vida_maxima;

    public FerramentasBean() {
    }

    public FerramentasBean(int id, String nome, int horasUso, int vida_maxima) {
        this.id = id;
        this.nome = nome;
        this.horasUso = horasUso;
        this.vida_maxima = vida_maxima;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getHorasUso() {
        return horasUso;
    }

    public void setHorasUso(int horasUso) {
        this.horasUso = horasUso;
    }

    public int getVida_maxima() {
        return vida_maxima;
    }

    public void setVida_maxima(int vida_maxima) {
        this.vida_maxima = vida_maxima;
    }
    public double getPercentualDesgaste() {
    return (horasUso * 100.0) / vida_maxima;
    }
}

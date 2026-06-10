package model;

import java.io.Serializable;

// A interface Serializable permite que o objeto seja gravado em arquivo binário
public class Pessoa implements Serializable {
    // Atributos privados encapsulados
    private int id;
    private String nome;

    // Construtor padrão (sem parâmetros) obrigatório
    public Pessoa() {
    }

    // Construtor completo para inicializar os dados facilmente
    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Métodos Getters e Setters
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

    // Método para exibir os dados no console
    public void exibir() {
        System.out.println("Id: " + id);
        System.out.println("Nome: " + nome);
    }
}
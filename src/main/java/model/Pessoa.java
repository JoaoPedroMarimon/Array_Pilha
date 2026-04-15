/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 10726112374
 */
public abstract class Pessoa {
// Atributos

    private int id;
    private String nome;
    private int idade;
// Método Construtor de Objeto Vazio

    public Pessoa() {
    }
// Método Construtor de Objeto, inserindo dados

    public Pessoa(int id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }
// Métodos GET e SET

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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    public String paraString() {
        return "id=" + id + ", nome=" + nome + ", idade=" + idade;
    }
}

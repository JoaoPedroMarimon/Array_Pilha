/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 10726112374
 */
import java.util.*;
import dao.AlunoDAO;

public class Aluno extends Pessoa {

    private String curso;
    private int fase;

    public Aluno() {
        this(0, "", 0, "", 0);
    }

    public Aluno(int id, String nome, int idade, String curso, int fase) {
        super(id, nome, idade);
        this.curso = curso;
        this.fase = fase;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getFase() {
        return fase;
    }

    public void setFase(int fase) {
        this.fase = fase;
    }

    @Override
    public String toString() {
        return super.paraString()
                + "\n Curso: " + this.getCurso()
                + "\n Fase:" + this.getFase()
                + "\n -----------";
    }

// Retorna a Lista de Alunos(objetos)
    public ArrayList<Aluno> getMinhaLista() {
        return AlunoDAO.getMinhaLista();
    }
// Cadastra novo aluno

    public boolean insertAlunoBD(Aluno objeto) {
        AlunoDAO.getMinhaLista().add(objeto);
        return true;
    }
// Deleta um aluno específico pelo seu campo ID

    public boolean deleteAlunoBD(int id) {
        int indice = this.procuraIndice(id);
        AlunoDAO.getMinhaLista().remove(indice);
        return true;
    }
// Edita um aluno específico pelo seu campo ID

    public boolean updateAlunoBD(int id, Aluno objeto) {
        int indice = this.procuraIndice(id);
        AlunoDAO.getMinhaLista().set(indice, objeto);
        return true;
    }
// procura o ÍNDICE de objeto da MinhaLista que contém o ID enviado.

    private int procuraIndice(int id) {
        for (int i = 0; i < AlunoDAO.getMinhaLista().size(); i++) {
            if (AlunoDAO.getMinhaLista().get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

}

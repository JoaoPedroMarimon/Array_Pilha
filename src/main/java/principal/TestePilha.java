/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author 10726112374
 */

import model.Aluno;
import java.util.*;

public class TestePilha {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Aluno> pilha = new Stack<>();

        int opcao;

        do {
            System.out.println("\n==== MENU PILHA ====");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Remover topo");
            System.out.println("3 - Ver topo");
            System.out.println("4 - Listar pilha");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Curso: ");
                    String curso = sc.nextLine();

                    System.out.print("Fase: ");
                    int fase = sc.nextInt();

                    pilha.push(new Aluno(id, nome, idade, curso, fase));
                    System.out.println("Aluno inserido!");
                    break;

                case 2:
                    if (!pilha.isEmpty()) {
                        System.out.println("Removido:");
                        System.out.println(pilha.pop()); // usa toString()
                    } else {
                        System.out.println("Pilha vazia!");
                    }
                    break;

                case 3:
                    if (!pilha.isEmpty()) {
                        System.out.println("Topo:");
                        System.out.println(pilha.peek()); // usa toString()
                    } else {
                        System.out.println("Pilha vazia!");
                    }
                    break;

                case 4:
                    if (pilha.isEmpty()) {
                        System.out.println("Pilha vazia!");
                    } else {
                        System.out.println("\n--- PILHA ---");
                        for (Aluno a : pilha) {
                            System.out.println(a); // usa toString()
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
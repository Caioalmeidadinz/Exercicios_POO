package src;

import Vetor.Vetor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tamanho inicial do vetor: ");
        Vetor v = new Vetor(sc.nextInt());

        int op;
        do {
            System.out.println("\n1-Inserir  2-Buscar posicao  3-Tamanho  4-Mostrar todos  0-Sair");
            op = sc.nextInt();
            sc.nextLine(); // limpa o Enter

            if (op == 1) {
                System.out.print("Texto: ");
                v.insert(sc.nextLine());
                System.out.println("Inserido!");
            } else if (op == 2) {
                System.out.print("Posicao: ");
                String s = v.get(sc.nextInt());
                System.out.println(s == null ? "Posicao vazia ou invalida (null)" : "Valor: " + s);
            } else if (op == 3) {
                System.out.println("Elementos inseridos: " + v.size());
            } else if (op == 4) {
                for (int i = 0; i < v.size(); i++) {
                    System.out.println(i + ": " + v.get(i));
                }
            }
        } while (op != 0);

        sc.close();

    }
}
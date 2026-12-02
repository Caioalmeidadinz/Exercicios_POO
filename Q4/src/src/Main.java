package src;

import Gabarito.Gabarito;
import Prova.Prova;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Gabarito g = new Gabarito(15);

        g.definirResposta(0, 'A');
        g.definirResposta(1, 'B');
        g.definirResposta(2, 'C');
        g.definirResposta(3, 'D');
        g.definirResposta(4, 'E');
        g.definirResposta(5, 'A');
        g.definirResposta(6, 'B');
        g.definirResposta(7, 'C');
        g.definirResposta(8, 'D');
        g.definirResposta(9, 'E');
        g.definirResposta(10, 'A');
        g.definirResposta(11, 'B');
        g.definirResposta(12, 'C');
        g.definirResposta(13, 'D');
        g.definirResposta(14, 'E');

        Prova aluno1 = new Prova(15, g);
        Prova aluno2 = new Prova(15, g);

        System.out.println("RESPOSTAS DO ALUNO 1");

        for (int i = 0; i < 15; i++) {
            System.out.print("Questao " + (i + 1) + ": ");
            char resposta = sc.next().toUpperCase().charAt(0);

            aluno1.respostaAluno(resposta);

        }

        System.out.println();
        System.out.println("RESPOSTAS DO ALUNO 2");

        for (int i = 0; i < 15; i++) {
            System.out.print("Questao " + (i + 1) + ": ");
            char resposta = sc.next().toUpperCase().charAt(0);

            aluno2.respostaAluno(resposta);
        }

        System.out.println();
        System.out.println("RESULTADOS");

        System.out.println("Aluno 1:");
        System.out.println("Acertos: " + aluno1.acertos());
        System.out.println("Nota: " + aluno1.nota());

        System.out.println();
        System.out.println("Aluno 2:");
        System.out.println("Acertos: " + aluno2.acertos());
        System.out.println("Nota: " + aluno2.nota());

        System.out.println("\nMaior nota: " + aluno1.maior(aluno2));

        sc.close();

    }
}
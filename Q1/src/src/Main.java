package src;

import CalculoNota.CalculoNota;

import java.util.Locale;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite o numero da matricula: ");
        String matricula = sc.nextLine();

        System.out.print("Digite a primeira nota: ");
        double nota1 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();

        System.out.print("Digite anota do trabalho: ");
        double trabalho = sc.nextDouble();

        //O construtor que receber os valores referente aos parametros inseridos
        CalculoNota calculo = new CalculoNota(nota1, nota2, trabalho);

        System.out.println();
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.printf("Media: %.2f%n", calculo.media()); //acesso aos metodos da class CalculoNota
        System.out.printf("Nota Final necessaria: %.2f%n", calculo.finalNecessaria()); // mesma coisa


        sc.close();

    }
}


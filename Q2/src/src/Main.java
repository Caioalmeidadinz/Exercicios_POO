package src;

import Data.Data;

import java.util.Scanner;

public class Main{
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Data (dia mes ano): ");
        int dia = sc.nextInt(), mes = sc.nextInt(), ano = sc.nextInt();
        Data d = new Data(dia, mes, ano);
        // Se a data for invalida, o construtor troca por 1/1/1
        if (d.getDia() != dia || d.getMes() != mes || d.getAno() != ano) {
            System.out.println("Data invalida! Configurada como 01/01/0001.");
        }

        int op;
        do {
            System.out.println("\n1-Ver data  2-Mes por extenso  3-Bissexto  4-Comparar  5-Clonar  0-Sair");
            op = sc.nextInt();

            if (op == 1) {
                System.out.println(d.getDia() + "/" + d.getMes() + "/" + d.getAno());
            } else if (op == 2) {
                System.out.println("Mes: " + d.getMesExtenso());
            } else if (op == 3) {
                System.out.println(d.getAno() + (Data.bissexto(d.getAno()) ? " e bissexto" : " nao e bissexto"));
            } else if (op == 4) {
                System.out.print("Outra data (dia mes ano): ");
                Data outra = new Data(sc.nextInt(), sc.nextInt(), sc.nextInt());
                int r = d.comparar(outra);
                System.out.println(r == 0 ? "Iguais" : r > 0 ? "Sua data e maior" : "Sua data e menor");
            } else if (op == 5) {
                Data copia = d.clone();
                System.out.println("Copia: " + copia.getDia() + "/" + copia.getMes() + "/" + copia.getAno());
                System.out.println("Mesmo objeto? " + (d == copia));
            }
        } while (op != 0);

        sc.close();
    }
}
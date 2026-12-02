package src;

import VetorOrdenado.VetorOrdenado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        VetorOrdenado a = new VetorOrdenado(2);
        VetorOrdenado b = new VetorOrdenado(2);

        int op;
        do {
            System.out.println("\n1-Inserir em A  2-Inserir em B  3-Mostrar A  4-Mostrar B  5-Merge A+B  0-Sair");
            op = sc.nextInt();
            sc.nextLine(); // limpa o Enter

            if (op == 1 || op == 2) {
                System.out.print("Texto: ");
                String texto = sc.nextLine();
                if (op == 1) a.insert(texto); else b.insert(texto);
                System.out.println("Inserido!");
            } else if (op == 3) {
                imprimir(a);
            } else if (op == 4) {
                imprimir(b);
            } else if (op == 5) {
                System.out.println("Merge:");
                imprimir(a.merge(b));
            }
        } while (op != 0);
    }

    static void imprimir(VetorOrdenado v) {
        for (int i = 0; i < v.size(); i++) {
            System.out.println(i + ": " + v.get(i));
        }
    }
}

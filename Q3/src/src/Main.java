package src;

import Data.Data;
import Voo.Voo;

import java.util.Locale;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // Numero do Voo
        System.out.print("Digite o numero do Voo: ");
        int numVoo = sc.nextInt();

        // Data do Voo
        System.out.print("Digite o dia: ");
        int dia = sc.nextInt();
        System.out.print("Digite o mes: ");
        int mes = sc.nextInt();
        System.out.print("Digite o ano: ");
        int ano = sc.nextInt();
        Data data = new Data(dia, mes, ano);

        //Horario
        System.out.print("Digite a hora: ");
        int hora = sc.nextInt();
        System.out.print("Digite os minutos: ");
        int min = sc.nextInt();
        if(!Voo.verificarHorario(hora, min)){
            System.out.println("Horario invalido!");
            return;

        }

        //Informação do Voo
        Voo voo = new Voo(numVoo, String.format("%02d:%02d", hora, min), data, 100);

        //Relatorio
        int op;

        do {
            System.out.println("\n1-Dados  2-Proxima livre  3-Ocupar  4-Vagas  5-Verificar cadeira  0-Sair");
            op = sc.nextInt();

            if (op == 1) {
                Data d = voo.getData();
                System.out.println("Voo " + voo.getVoo() + " - " + d.getDia() + " de "
                        + d.getMesExtenso() + " de " + d.getAno() + " as " + voo.getHora());
            } else if (op == 2) {
                System.out.println("Proxima livre: " + voo.proximoLivre());
            } else if (op == 3) {
                System.out.print("Cadeira: ");
                System.out.println(voo.ocupa(sc.nextInt()) ? "Ocupada!" : "Indisponivel!");
            } else if (op == 4) {
                System.out.println("Vagas: " + voo.vagas());
            } else if (op == 5) {
                System.out.print("Cadeira: ");
                System.out.println(voo.verificar(sc.nextInt()) ? "Ocupada" : "Livre ou inexistente");
            }
        } while (op != 0);


        sc.close();

    }
}
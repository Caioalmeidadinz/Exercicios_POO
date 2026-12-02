package Voo;

import Data.Data;

public class Voo {
    private int numVoo;
    private Data data;
    private String hora;
    //Vai retornar verdadeiro ou falso se tiver ocupada ou não
    private boolean[] cadeiras;

    //Construtor
    public Voo(int numVoo, String hora, Data data, int numCadeiras){
        this.numVoo = numVoo;
        this.hora = hora;
        this.data = data;
        //vai retornar as cadeiras com o tamanho recebido pelo numero de cadeiras
        this.cadeiras = new boolean[numCadeiras];
    }

    // Vai verificar se tem espaço livre
    public int proximoLivre() {
        //Repete ate o tamanho que tem o parametro cadeira
        for(int i = 0; i < this.cadeiras.length; ++i) {
            //se for verdade vai retornar o valor da proxima livre
            if (!this.cadeiras[i]) {
                return i + 1;
            }
        }

        return 0;
    }

    //Verifica se a cadeira esta livre ou ocupada || se existe ou não
    public boolean verificar(int cadeira) {
        //Condição para isso funcionar
        if (cadeira < 1 || cadeira > cadeiras.length) {
            return false;
        }
        return cadeiras[cadeira - 1];
    }

    // Verifica se esta ocupada
    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > cadeiras.length || cadeiras[cadeira - 1]) {
            return false;
        }
        cadeiras[cadeira - 1] = true;
        return true;
    }

    //verifica wuantos espaços livres tem
    public int vagas() {
        int livres = 0;


        for(boolean lugar : this.cadeiras) {
            if (!lugar) {
                livres++;
            }
        }

        return livres;
    }

    //Verifica se a hora do Voo existe
    public static boolean verificarHorario(int hora, int min) {
        return hora >= 0 && hora <= 23 && min >= 0 && min <= 59;
    }

    public int getVoo() {
        return this.numVoo;
    }

    public String getHora() {
        return this.hora;
    }

    public Data getData() {
        return this.data.clone();
    }
}

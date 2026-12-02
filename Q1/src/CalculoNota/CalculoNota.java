package CalculoNota;

public class CalculoNota {
    private double nota1;
    private double nota2;
    private double trabalho;

    // Construtor
    public CalculoNota(double nota1, double nota2, double trabalho){
        // O this funciona para acessar os parametros referente ao objeto
        // Os parametros declarados na função se referem ao que vai ser recebido
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.trabalho = trabalho;

    }

    //Calculo da media
    public double media(){
        double result = ((nota1 * 2.5) + (nota2 * 2.5) + (trabalho * 2)) / 7;
        return result;

    }

    // Faz o calculo para saber quantos pontos falta para tirar na prova
    public double finalNecessaria(){
        if(media() >= 7){
            return  0;

        }else{
            return 10 - media();

        }
    }

}


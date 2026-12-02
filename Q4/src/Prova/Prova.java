package Prova;

import Gabarito.Gabarito;

public class Prova {
    private char[] questao;
    private int contador = 0;
    private Gabarito gabarito;
    private int numQuestoes = 15;

    public Prova(int numQuestoes, Gabarito gabarito){
        this.numQuestoes = numQuestoes;
        this.gabarito = gabarito;
        this.questao = new char[numQuestoes];

    }

    public void respostaAluno(char resposta){
        if(contador < 15){
            questao[contador] = resposta;
            contador++;

        }
    }

    public int acertos(){
        int cont = 0;

        for(int i = 0; i < numQuestoes; i++){
            if(questao[i] == gabarito.respostaQuestao(i)){
                cont++;

            }
        }

        return cont;

    }

    public double nota(){
        double nota = 0;

        for(int i = 0; i < numQuestoes; i++){
            if(questao[i] == gabarito.respostaQuestao(i)){
                if(numQuestoes < 15){
                    nota += 0.5;

                }else{
                    nota += 1.0;

                }
            }
        }

        return nota;

    }

    public double maior(Prova outraProva) {
        if(this.acertos() > outraProva.acertos()){
            return this.nota();

        }else if(this.acertos() < outraProva.acertos()){
            return outraProva.nota();


        }else{
            if(this.nota() >= outraProva.nota()){
                return this.nota();

            }else{
                return Math.max(this.nota(), outraProva.nota());

            }
        }
    }


}

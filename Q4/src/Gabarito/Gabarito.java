package Gabarito;

public class Gabarito {
    private char[] resposta;

    //Construtor
    public Gabarito(int numQuestao){
        this.resposta = new char[numQuestao];

    }

    //Define as respostas certas
    public void definirResposta(int numQuestao, char resposta){
        this.resposta[numQuestao] = resposta;

    }

    // Mostra a resposta da questão
    public char respostaQuestao(int numQuestao){
        return resposta[numQuestao];

    }
}

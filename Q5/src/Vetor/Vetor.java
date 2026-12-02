package Vetor;

public class Vetor {
    private String[] elementos;
    private int quantidade;

    public Vetor(int tamanhoInicial) {
        if (tamanhoInicial < 1) {
            tamanhoInicial = 1;

        }
        elementos = new String[tamanhoInicial];
        quantidade = 0;
    }

    public void insert(String texto) {
        if (quantidade == elementos.length) {
            String[] novo = new String[elementos.length * 2];

            for (int i = 0; i < quantidade; i++) {
                novo[i] = elementos[i];
            }

            elementos = novo;
        }

        elementos[quantidade] = texto;
        quantidade++;
    }

    public String get(int posicao) {
        if (posicao < 0 || posicao >= quantidade) {
            return null;
        }
        return elementos[posicao];
    }

    public int size() {
        return quantidade;
    }
}

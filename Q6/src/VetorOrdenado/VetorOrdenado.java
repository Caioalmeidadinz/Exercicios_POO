package VetorOrdenado;

public class VetorOrdenado {
    private String[] elementos;
    private int quantidade;

    public VetorOrdenado(int tamanhoInicial){
        if(tamanhoInicial < 1){
            tamanhoInicial = 1;

        }

        elementos = new String[tamanhoInicial];
        quantidade = 0;

    }

    public void insert(String texto){
        if(quantidade == elementos.length){
            String[] novo = new String[elementos.length * 2];

            for(int i = 0; i < quantidade; i++){
                novo[i] = elementos[i];

            }

            elementos = novo;

        }

        int i = quantidade;
        while(i > 0 && elementos[i - 1]. compareToIgnoreCase(texto) > 0){
            elementos[i] = elementos[i - 1];
            i--;

        }

        elementos[i] = texto;
        quantidade++;

    }

    public String get(int posicao){
        if(posicao < 0 || posicao >= quantidade){
            return null;

        }

        return elementos[posicao];

    }

    public int size(){
        return quantidade;

    }

    public VetorOrdenado merge(VetorOrdenado outro){
        VetorOrdenado resultado = new VetorOrdenado(this.quantidade + outro.quantidade);
        int i = 0;
        int j = 0;
        while(i < this.quantidade && j < outro.quantidade){
            if(this.elementos[i].compareToIgnoreCase(outro.elementos[j]) <= 0){
                resultado.insert(this.elementos[i]);
                i++;

            }else{
                resultado.insert(outro.elementos[j]);
                j++;

            }
        }

        while(i < this.quantidade){
            resultado.insert(this.elementos[i]);
            i++;

        }

        while(j < outro.quantidade){
            resultado.insert(outro.elementos[j]);
            j++;

        }

        return resultado;
    }

}
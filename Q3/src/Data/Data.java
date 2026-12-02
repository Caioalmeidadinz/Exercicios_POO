package Data;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    //Usa o construtor para validar e fazer que o objeto receba os parametros
    public Data(int dia, int mes, int ano) {
        if (validarData(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } else {
            //Se não for valido o construtor retorna o valor 1/1/1
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }

    }

    // Valida a data para saber se eh possivel
    private boolean validarData(int dia, int mes, int ano){
        //Verifica se as datas são possiveis
        if(ano < 1) return false;
        if(mes < 1 || mes > 12) return false;
        // confere o dia para saber se ele esta certo
        if(dia < 1 || dia > conferirData(mes, ano)) return false;
        return true;

    }

    //verifica se o ano eh bissexto
    public static boolean bissexto(int ano) {
        return ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0;
    }

    //Recebe o mes e o ano e ve a quantidade de dias para ver se existe
    private static int conferirData(int mes, int ano) {
        switch (mes) {
            case 2:
                return bissexto(ano) ? 29 : 28;
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            default:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
        }
    }

    //Mostra o valor que esta no objeto
    public int getDia() {
        return this.dia;
    }

    public int getMes() {
        return this.mes;
    }

    public int getAno() {
        return this.ano;
    }

    // Vai digitar o mes dependendo da posição do vetor
    public String getMesExtenso() {
        String[] nomes = new String[]{"Janeiro", "Fevereiro", "Marco", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
        return nomes[this.mes - 1];
    }

    // compara a tada para saber se sao iguais maior ou menor
    public int comparar(Data data) {
        if (this.ano > data.ano) {
            return 1;
        } else if (this.ano < data.ano) {
            return -1;
        } else if (this.mes > data.mes) {
            return 1;
        } else if (this.mes < data.mes) {
            return -1;
        } else if (this.dia > data.dia) {
            return 1;
        } else {
            return this.dia < data.dia ? -1 : 0;
        }
    }

    // Clona os parametros que estão no objeto criando outro
    public Data clone() {
        return new Data(this.dia, this.mes, this.ano);
    }
}

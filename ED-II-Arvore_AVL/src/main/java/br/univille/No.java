package br.univille;

public class No {
    int chave;
    int altura;
    No parente;
    No subarvoreEsquerda;
    No subarvoreDireita;

    public No(int chave) {
        this.chave = chave;
        this.altura = 1;
    }

    public void atualizarAltura() {
        int alturaEsquerda = (subarvoreEsquerda != null) ? subarvoreEsquerda.altura : 0;
        int alturaDireita = (subarvoreDireita != null) ? subarvoreDireita.altura : 0;
        altura = 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    public int obterFatorBalanceamento() {
        int alturaEsquerda = (subarvoreEsquerda != null) ? subarvoreEsquerda.altura : 0;
        int alturaDireita = (subarvoreDireita != null) ? subarvoreDireita.altura : 0;
        return alturaEsquerda - alturaDireita;
    }
}
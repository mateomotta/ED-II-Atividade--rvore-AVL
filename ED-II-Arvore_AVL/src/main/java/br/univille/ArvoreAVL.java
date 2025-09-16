package br.univille;

public class ArvoreAVL {
    No raiz;

    public void inserir(int chave) {
        raiz = inserirRecursivamente(raiz, null, chave);
    }

    private No inserirRecursivamente(No noAtual, No noPai, int chave) {
        if (noAtual == null) {
            No novoNo = new No(chave);
            novoNo.parente = noPai;
            return novoNo;
        }

        if (chave < noAtual.chave) {
            noAtual.subarvoreEsquerda = inserirRecursivamente(noAtual.subarvoreEsquerda, noAtual, chave);
        } else if (chave > noAtual.chave) {
            noAtual.subarvoreDireita = inserirRecursivamente(noAtual.subarvoreDireita, noAtual, chave);
        } else {
            return noAtual;
        }

        noAtual.atualizarAltura();

        return verificarEBalancear(noAtual, chave);
    }
    
    private No verificarEBalancear(No no, int chave) {
        int fatorBalanceamento = no.obterFatorBalanceamento();

        if (fatorBalanceamento > 1) {
            if (chave < no.subarvoreEsquerda.chave) {
                return executarRotacaoDireita(no);
            }
            if (chave > no.subarvoreEsquerda.chave) {
                no.subarvoreEsquerda = executarRotacaoEsquerda(no.subarvoreEsquerda);
                return executarRotacaoDireita(no);
            }
        }

        if (fatorBalanceamento < -1) {
            if (chave > no.subarvoreDireita.chave) {
                return executarRotacaoEsquerda(no);
            }
            if (chave < no.subarvoreDireita.chave) {
                no.subarvoreDireita = executarRotacaoDireita(no.subarvoreDireita);
                return executarRotacaoEsquerda(no);
            }
        }

        return no;
    }

    private No executarRotacaoEsquerda(No no) {
        No filhoDireito = no.subarvoreDireita;
        No subarvoreEsquerdaDoFilho = filhoDireito.subarvoreEsquerda;

        filhoDireito.subarvoreEsquerda = no;
        no.subarvoreDireita = subarvoreEsquerdaDoFilho;
        
        filhoDireito.parente = no.parente;
        no.parente = filhoDireito;
        if (subarvoreEsquerdaDoFilho != null) {
            subarvoreEsquerdaDoFilho.parente = no;
        }

        no.atualizarAltura();
        filhoDireito.atualizarAltura();

        return filhoDireito;
    }

    private No executarRotacaoDireita(No no) {
        No filhoEsquerdo = no.subarvoreEsquerda;
        No subarvoreDireitaDoFilho = filhoEsquerdo.subarvoreDireita;

        filhoEsquerdo.subarvoreDireita = no;
        no.subarvoreEsquerda = subarvoreDireitaDoFilho;

        filhoEsquerdo.parente = no.parente;
        no.parente = filhoEsquerdo;
        if (subarvoreDireitaDoFilho != null) {
            subarvoreDireitaDoFilho.parente = no;
        }

        no.atualizarAltura();
        filhoEsquerdo.atualizarAltura();

        return filhoEsquerdo;
    }
    
    public void exibirArvore() {
        percorrerEmOrdem(raiz);
        System.out.println();
    }
    
    private void percorrerEmOrdem(No no) {
        if (no != null) {
            percorrerEmOrdem(no.subarvoreEsquerda);
            System.out.print(no.chave + " ");
            percorrerEmOrdem(no.subarvoreDireita);
        }
    }
}
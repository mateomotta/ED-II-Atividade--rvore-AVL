package br.univille;

public class Main {
    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();

        int[] dados = {50, 25, 75, 10, 30, 60, 80, 5, 15};

        for (int valor : dados) {
            System.out.println("Inserindo: " + valor);
            arvore.inserir(valor);
        }

        System.out.print("Árvore em ordem: ");
        arvore.exibirArvore(); 
    }
}
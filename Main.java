class No {
    int chave;
    No esquerda;
    No direita;

    public No(int chave) {
        this.chave = chave;
        this.esquerda = null;
        this.direita = null;
    }
}

class BST {

    private No raiz;

    public void inserir(int chave) {
        raiz = inserir(raiz, chave);
    }

    private No inserir(No no, int chave) {

        if (no == null) {
            return new No(chave);
        }

        if (chave < no.chave) {
            no.esquerda = inserir(no.esquerda, chave);
        } 
        else if (chave > no.chave) {
            no.direita = inserir(no.direita, chave);
        }

        return no;
    }

    public boolean buscar(int chave) {
        return buscar(raiz, chave);
    }

    private boolean buscar(No no, int chave) {

        if (no == null) {
            return false;
        }

        if (chave == no.chave) {
            return true;
        }

        if (chave < no.chave) {
            return buscar(no.esquerda, chave);
        }

        return buscar(no.direita, chave);
    }

    public void emOrdem() {
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No no) {

        if (no == null) {
            return;
        }

        emOrdem(no.esquerda);

        System.out.print(no.chave + " ");

        emOrdem(no.direita);
    }
}

public class Main {

    public static void main(String[] args) {

        BST arvore = new BST();

        // Números alterados
        int[] chaves = {55, 35, 75, 25, 45, 65, 85};

        for (int chave : chaves) {
            arvore.inserir(chave);
        }

        System.out.print("Árvore em ordem crescente: ");
        arvore.emOrdem();

        System.out.println("Buscar 45: " + arvore.buscar(45));
        System.out.println("Buscar 90: " + arvore.buscar(90));
    }
}
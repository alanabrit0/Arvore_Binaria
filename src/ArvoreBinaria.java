public class ArvoreBinaria {
    private No raiz;

    public ArvoreBinaria(){
        this.raiz = null;
    }

    //para que a arvore seja null ao inicia-la
    public boolean estaVazia(){
        return (this.raiz == null); // função refatorada
//        if (this.raiz == null) {
//            return true;
//        } else {
//            return false;
//        }
    }

    // recursividade é chamar a função chamar a própria função
    // ao inserir na arvore vai inserir na raiz e validar nivel a nivel, por isso tem que ser
    // inserido um a 1
    private No inserirRecursivo(No atual, int valor){
        if (atual == null){
            // chega no local de inserir
            return new No(valor);
        }
        // se o valor for menor q o valor que estou, insere a esquerda, se n, direita
        if (valor < atual.valor){
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        } else {
            System.out.println("Valor já existe!");
        }
        return atual;
    }
    // vai navegando pela árvore nível a nivel até encontrar um local que pode parar e
    // inserir um novo valor

    // responsável por chamar a inserção
    public void inserir(int valor){
        raiz = inserirRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(No atual, int valor){
        if (atual == null){
            return false;
        }
        if (valor == atual.valor){
            return true;
        }
        if (valor < atual.valor){
            return buscarRecursivo(atual.esquerda, valor);
        } else {
            return buscarRecursivo(atual.direita, valor);
        }
    }

    public boolean buscar(int valor){
        return buscarRecursivo(raiz, valor);
    }

    // para buscar menor valor ir para a esquerda
    private int encontrarMenorValor(No no){
        int menor = no.valor;
        while (no.esquerda != null){
            menor = no.esquerda.valor;
            no = no.esquerda;
        }
        return menor;
    }

    private No removerRecursivo(No atual, int valor){
        if (atual == null) {
            System.out.println("Valor não encontrado!!");
            return null;
        }
        if (valor < atual.valor){
            atual.esquerda = removerRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = removerRecursivo(atual.direita, valor);
        } else {
            // Caso 1: nó sem filhos
            // como n tem filho o nó tem q ser null
            if (atual.esquerda == null && atual.direita == null){
                return null;
            }
            //Caso 2: o nó tem só filho direito
            if (atual.esquerda == null){
                return atual.direita;
            }
            // Caso 3: apenas filho esquerdo
            if (atual.direita == null){
                return atual.esquerda;
            }
            // Caso 4: tem dois filhos
            int menor = encontrarMenorValor(atual.direita);
            atual.valor = menor;
            atual.direita = removerRecursivo(atual.direita, menor);
        }
        return atual;
    }

    public void remover(int valor){
        raiz = removerRecursivo(raiz, valor);
    }

    private void listarEmOrdemRecursivo(No atual){
        if (atual != null){
            listarEmOrdemRecursivo(atual.esquerda);
            System.out.println(atual.valor + " ");
            listarEmOrdemRecursivo(atual.direita);
        }
    }

    public void listarEmOrdem(){
        if (estaVazia()){
            System.out.println("A arvore está vazia!");
        } else {
            listarEmOrdemRecursivo(raiz);
            System.out.println();
        }
    }

    private void listarPreOrdemRecursivo(No atual){
        if (atual != null){
            System.out.println(atual.valor + " ");
            listarPreOrdemRecursivo(atual.esquerda);
            listarPreOrdemRecursivo(atual.direita);
        }
    }

    public void listarPreOrdem(){
        if (estaVazia()){
            System.out.println("A arvore está vazia!");
        } else {
            listarPreOrdemRecursivo(raiz);
            System.out.println();
        }
    }

    private void listarPosOrdemRecursivo(No atual){
        if (atual != null){
            listarPreOrdemRecursivo(atual.esquerda);
            listarPreOrdemRecursivo(atual.direita);
            System.out.println(atual.valor + " ");
        }
    }

    public void listarPosOrdem(){
        if (estaVazia()){
            System.out.println("A arvore está vazia!");
        } else {
            listarPosOrdemRecursivo(raiz);
            System.out.println();
        }
    }

}
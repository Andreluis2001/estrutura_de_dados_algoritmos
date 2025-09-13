class Main{

    public static void pilha(){
        Pilha<String> pilha = new Pilha<String>("Linguagens De Programação");

        pilha.push("Julia");
        pilha.push("R");
        pilha.push("Haskell");
        pilha.imprimirPilha();
        System.out.println("--------------------------");
        System.out.println("Removido " + pilha.pop());
        System.out.println("--------------------------");
        pilha.imprimirPilha();
        System.out.println("--------------------------");
        pilha.push("HolyC");
        pilha.push("Brainf*ck");
        pilha.imprimirPilha();
        System.out.println("--------------------------");
    }

    public static void fila(){
        Fila<String> fila = new Fila<String>("Alunos");

        fila.adicionar("João");
        fila.adicionar("Maria");
        fila.adicionar("Sergio");
        fila.imprimirFila();
        System.out.println("--------------------------");
        System.out.println("Removido: " + fila.remover());
        System.out.println("--------------------------");
        fila.imprimirFila();
        System.out.println("--------------------------");
        fila.adicionar("Pedro");
        fila.adicionar("Barbara");
        fila.imprimirFila();
        System.out.println("--------------------------");
    }

    public static void lista_dupla(){
        Lista<Produto> lista = new Lista<Produto>("Produtos");

        lista.addInicio(new Produto("Sabonete", 2.50));
        lista.addFim(new Produto("Caderno", 22.99));
        lista.addAtIdx(new Produto("Lápis", 1), 1);
        lista.imprimirLista();
        System.out.println("--------------------------");
        System.out.println("Removido: " + lista.removeAtIdx(1));
        System.out.println("--------------------------");
        lista.imprimirLista();
        System.out.println("--------------------------");
        lista.addInicio(new Produto("Papel Higiênico", 12.56));
        lista.addFim(new Produto("Feijão 1Kg", 7.99));
        lista.imprimirLista();
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        
        pilha();
        System.out.println("---------------------------");
        fila();
        System.out.println("---------------------------");
        lista_dupla();
    }
}
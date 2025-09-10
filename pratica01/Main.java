class Main{
    public static void main(String[] args) {
        
        Fila<String> fila = new Fila<String>("Alunos");
        fila.adicionar("Julia");
        fila.adicionar("Sergio");
        fila.adicionar("João");
        fila.imprimirFila();
        System.out.println("---------------------");
        System.out.println("Removido: " + fila.remover());
        System.out.println("---------------------");
        fila.imprimirFila();
        System.out.println("---------------------");
        fila.adicionar("Maria");
        fila.adicionar("Paulo");
        fila.imprimirFila();

    }
}
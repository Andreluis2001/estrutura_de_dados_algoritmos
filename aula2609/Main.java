class Main {
    public static void main(String[] args) {
        
        ListaCircular<String> lista1 = new ListaCircular<String>("Alunos");


        lista1.addInicio("1");
        lista1.addFim("5");
        lista1.addInicio("2");
        lista1.addInicio("3");
        lista1.addInicio("4");
        lista1.imprimirLista();

    }
}
class Main {
    public static void main(String[] args) {
        
        Lista<String> lista1 = new Lista<String>("Alunos");


        lista1.addInicio("Andre");
        lista1.addInicio("Sheehs");
        lista1.addInicio("zoom");
        lista1.addFim("zoom");
        lista1.imprimirLista();
    }
}
public class Main{
    public static void main(String[] args) {
        ListaDupla<String> lista = new ListaDupla<String>("Alunos");

        lista.addInicio("Marcos");
        lista.addInicio("Roico");
        lista.addInicio("Adolfo");
        lista.addFinal("Gyokeres");
        lista.addFinal("Crisitano");
        lista.imprimirLista();
        System.out.println("Removido: " + lista.removeFinal());
        System.out.println("Removido: " + lista.removeFinal());
        System.out.println("Removido: " + lista.removeFinal());
        System.out.println("Removido: " + lista.removeFinal());
        System.out.println("Removido: " + lista.removeFinal());
        lista.imprimirLista();
    }
}
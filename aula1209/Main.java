public class Main{
    public static void main(String[] args) {
        ListaDupla<String> lista = new ListaDupla<String>("Alunos");

        lista.addInicio("Marcos");
        lista.addInicio("Roico");
        lista.addInicio("Adolfo");
        lista.addFinal("Gyokeres");
        lista.addFinal("Crisitano");
        lista.addAtIdx("Shen", 2);
        lista.imprimirLista();
        System.out.println("-----------------------");
        lista.removeAtIdx(5);
        lista.removeAtIdx(5);
        lista.removeAtIdx(0);
        lista.imprimirLista();
    }
}
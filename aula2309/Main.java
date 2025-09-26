public class Main{
    public static void main(String[] args) {
        Deque<String> deque = new Deque<String>("Alunos");

        deque.addInicio("Marcos");
        deque.addInicio("Ronaldo");
        deque.addInicio("Lucas");
        deque.addFinal("Paulo");
        deque.addFinal("Cristiano");
        System.out.println("-----------------------");
        deque.imprimirDeque();
        deque.destroiDeque();
        deque.imprimirDeque();
    }
}
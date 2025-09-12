public class Pilha<T>{
    
    private No<T> topo;
    private String nomePilha;

    public Pilha(){
        this("");
    }

    public Pilha(String nomePilha){
        this.nomePilha = nomePilha;
        this.topo = null;
    }

    public void imprimirPilha(){
        System.out.println("Pilha: " + this.nomePilha);
        if(this.topo == null){
            System.out.println("Pilha vazia!");
            return;
        }

        No<T> aux = topo;
        int idx = 1;
        while(aux != null){
            System.out.printf("%d: %s", idx, aux.toString());
            System.out.println();
            aux = aux.getNextNo();
            idx++;
        }
    }

    public void push(T dado){
        No<T> novoNo = new No<T>(dado);
        novoNo.setNextNo(this.topo);
        this.topo = novoNo;
    }

    public T pop(){
        if(this.topo == null){
            System.out.println("Pilha vazia!");
            return null;
        }

        T temp = topo.getDado();
        topo = topo.getNextNo();
        return temp;
    }

    public T peek(){
        return topo.getDado();
    }
}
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
        if(this.topo == null){
            System.out.println("Pilha vazia!");
            return;
        }

        No<T> aux = topo;
        while(aux != null){
            System.out.println("Dado { " + aux.getDado() + " }");
            aux = aux.getNextNo();
        }
    }

    public void push(T dado){
        No<T> novoNo = new No<T>(dado);
        if(this.topo == null){
            this.topo = novoNo;
        } else {
            novoNo.setNextNo(this.topo);
            this.topo = novoNo;
        }
    }

    public void pop(){
        if(this.topo == null){
            System.out.println("Pilha vazia!");
            return;
        }

        System.out.println("Removido " + topo.getDado());
        topo = topo.getNextNo();
    }
}
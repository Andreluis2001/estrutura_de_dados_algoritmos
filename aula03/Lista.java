public class Lista<T>{

    private String nomeLista;
    private No<T> primeiroNo;
    private No<T> ultimoNo;

    public Lista(){
        this("Lista");
    }

    public Lista(String nomeLista){
        this.nomeLista = nomeLista;
        this.primeiroNo = null;
        this.ultimoNo = null;
    }

    public void imprimirLista(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return;
        }

        No<T> aux = primeiroNo;
        while(aux != null){
            System.out.println("Nome { " + aux.getDado() + " }");
            aux = aux.getNextNo();
        }
    }

    public void addInicio(T dado){
        No<T> novoNo = new No<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            novoNo.setNextNo(primeiroNo);
            primeiroNo = novoNo;
        }; 
    }

    public void addFim(T dado){
        No<T> novoNo = new No<T>(dado);
        ultimoNo.setNextNo(novoNo);
    }
}
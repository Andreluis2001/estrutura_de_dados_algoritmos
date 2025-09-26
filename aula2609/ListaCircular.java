public class ListaCircular<T>{

    private String nomeLista;
    private No<T> primeiroNo;
    private int tamanho;

    public ListaCircular(){
        this("Lista");
    }

    public ListaCircular(String nomeLista){
        this.nomeLista = nomeLista;
        this.primeiroNo = null;
        this.tamanho = 0;
    }

    public void imprimirLista(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return;
        }

        No<T> aux = primeiroNo;
        int idx = primeiroNo.getIndice();
        while(idx != tamanho){
            System.out.println("Nome { " + aux.getDado() + " }");
            aux = aux.getNextNo();
            idx++;
        }
    }

    public void addInicio(T dado){
        No<T> novoNo = new No<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            tamanho++;
            return;
        }
        int i = 0;
        No<T> aux = primeiroNo;
        while(i != (tamanho - 1)){
            aux = aux.getNextNo();
            i++;
        }
        aux.setNextNo(novoNo);
        aux = novoNo;
        aux.setNextNo(primeiroNo);
        tamanho++;
    }

    public T removerInicio(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return null;
        } 

        T temp = primeiroNo.getDado();

        
        primeiroNo = primeiroNo.getNextNo();
        
        tamanho--;
        return temp;
    }


    public void addFim(T dado){
        No<T> novoNo = new No<T>(dado);
        novoNo.setIndice(tamanho);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            tamanho++;
            return;
        }
        int i = 0;
        No<T> aux = primeiroNo;
        while(i != (tamanho - 1)){
            aux = aux.getNextNo();
            i++;
        }
        aux.setNextNo(novoNo);
        aux = novoNo;
        aux.setNextNo(primeiroNo);
        tamanho++;
    }

    public T removerFim(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return null;
        }

        

        if(primeiroNo == ultimoNo) {
            primeiroNo = null;
        } else {
            No<T> aux = primeiroNo;

            while(aux.getNextNo() != ultimoNo){
                aux = aux.getNextNo();
            }

            ultimoNo = aux;
            ultimoNo.setNextNo(primeiroNo);
        }
        tamanho--;
        return temp;
    }
}
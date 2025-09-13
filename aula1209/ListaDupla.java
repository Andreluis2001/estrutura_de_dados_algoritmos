public class ListaDupla<T>{

    private String nomeLista;
    private NoDuplo<T> primeiroNo;
    private NoDuplo<T> ultimoNo;
    private int tamanho;

    public ListaDupla(String nomeLista){
        this.nomeLista = nomeLista;
        this.primeiroNo = null;
        this.ultimoNo = null;
        this.tamanho = 0;
    }

    public void imprimirLista(){
        System.out.println("Lista: " + this.nomeLista);
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return;
        }

        NoDuplo<T> aux = primeiroNo;
        while(aux != null){
            System.out.printf("%d: %s", aux.getIndice(), aux.getDado());
            System.out.println();
            aux = aux.getProximoNo();
        }
    }

    public void atualizaIndice(boolean asc){

        NoDuplo<T> aux = primeiroNo;
        if(asc){
            while(aux != null){
                int idx = aux.getIndice();
                idx++;
                aux.setIndice(idx);
                aux = aux.getProximoNo();
            }
        }else{
            while(aux != null){
                int idx = aux.getIndice();
                idx--;
                aux.setIndice(idx);
                aux = aux.getProximoNo();
            }
        }
        
    }
    
    public void addInicio(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            primeiroNo.setAnteriorNo(novoNo);
            novoNo.setProximoNo(primeiroNo);
            primeiroNo = novoNo;
        }
        atualizaIndice(true);
        this.tamanho++;
    }

    public T removeInicio(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return null;
        }
        T temp = primeiroNo.getDado();
        primeiroNo = primeiroNo.getProximoNo();
        if (primeiroNo != null){
            primeiroNo.setAnteriorNo(null); 
        } else {
            ultimoNo = null;
        }
        atualizaIndice(false);
        this.tamanho--;
        return temp;
    }

    public void addFinal(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            ultimoNo.setProximoNo(novoNo);
            novoNo.setAnteriorNo(ultimoNo);
            ultimoNo = novoNo;
        }
        this.tamanho++;
        ultimoNo.setIndice(tamanho);
    }

    public T removeFinal(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return null;
        }
        T temp = ultimoNo.getDado();
        ultimoNo = ultimoNo.getAnteriorNo();
        if(ultimoNo != null){
            ultimoNo.setProximoNo(null);
        }else{
            primeiroNo = null;
        }
        atualizaIndice(false);
        this.tamanho--; 
        return temp;
    }
}
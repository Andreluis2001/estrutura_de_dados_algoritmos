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

    public void atualizaIndice(){

        NoDuplo<T> aux = primeiroNo;
        int i = 0;
        while(aux != null){
            aux.setIndice(i);
            aux = aux.getProximoNo();
            i++;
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
        atualizaIndice();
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
        atualizaIndice();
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
        atualizaIndice();
        this.tamanho--; 
        return temp;
    }

    public void addAtIdx(T dado, int idx){

        if(idx == 0) {
            addInicio(dado);
            return;
        } else if(idx >= tamanho){
            addFinal(dado);
            return;
        }

        NoDuplo<T> novoNo = new NoDuplo<T>(dado);

        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
            return;
        }
            
        int i = 0;
        NoDuplo<T> aux1 = primeiroNo;
        while(i != (idx - 1)){
            aux1 = aux1.getProximoNo();
            i++;
        }
        NoDuplo<T> aux2 = aux1.getProximoNo();
        aux1.setProximoNo(novoNo);
        aux2.setAnteriorNo(novoNo);
        novoNo.setProximoNo(aux2);
        novoNo.setAnteriorNo(aux1);
        atualizaIndice();
        this.tamanho++;
    }

    public T removeAtIdx(int idx){

        if(idx >= (tamanho - 1)){
            T temp = removeFinal();
            return temp;
        }

        if(idx == 0){
            T temp = removeInicio();
            return temp;
        }

        int i = 0;
        NoDuplo<T> aux1 = primeiroNo;
        while(i != (idx-1)){
            aux1 = aux1.getProximoNo();
            i++;
        }

        NoDuplo<T> aux2 = ultimoNo;
        int j = tamanho - 1;
        while(j != (idx + 1)){
            aux2 = aux2.getAnteriorNo();
            j--;
        }

        T temp = aux1.getProximoNo().getDado();
        aux1.setProximoNo(aux2);
        aux2.setAnteriorNo(aux1);

        this.tamanho--;
        atualizaIndice();
        return temp;
    }
}
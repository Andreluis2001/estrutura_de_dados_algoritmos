public class Deque<T>{

    private String nomeDeque;
    private NoDuplo<T> primeiroNo;
    private NoDuplo<T> ultimoNo;
    private int tamanho;

    public Deque(String nomeLista){
        this.nomeDeque = nomeLista;
        this.primeiroNo = null;
        this.ultimoNo = null;
        this.tamanho = 0;
    }

    public void imprimirDeque(){
        System.out.println("Deque: " + this.nomeDeque);
        if(primeiroNo == null){
            System.out.println("Deque vazio!");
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

    public T peekInicio(){
        return primeiroNo.getDado();
    }
    
    public void addInicio(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = ultimoNo = novoNo;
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
            System.out.println("Deque vazio!");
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

    public T peekFinal(){
        return ultimoNo.getDado();
    }

    public void addFinal(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = ultimoNo = novoNo;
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
            System.out.println("Deque vazio!");
            return null;
        }
        T temp = ultimoNo.getDado();
        ultimoNo = ultimoNo.getAnteriorNo();
        if(ultimoNo != null){
            ultimoNo.setProximoNo(null);
        } else {
            primeiroNo = null;
        }
        atualizaIndice();
        this.tamanho--; 
        return temp;
    }

    public int tamanhoDeque(){
        return this.tamanhoDeque;
    }

    public void destroiDeque(){
        primeiroNo = null;
        ultimoNo = null;
    }
}
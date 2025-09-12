public class Lista<T>{

    private String nomeLista;
    private NoDuplo<T> primeiroNo;
    private NoDuplo<T> ultimoNo;
    private int tamanhoLista;

    public Lista(String nomeLista){
        this.nomeLista = nomeLista;
        this.primeiroNo = null;
        this.ultimoNo = null;
        this.tamanhoLista = 0;
    }

    public void imprimirLista(){
        System.out.println("Lista: " + this.nomeLista);
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return;
        }

        NoDuplo<T> aux = primeiroNo;
        int idx = 1;
        while(aux != null){
            System.out.printf("%d: %s", idx, aux.getDado());
            System.out.println();
            aux = aux.getNextNo();
            idx++;
        }
    }

    public void addInicio(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            primeiroNo.setPrevNo(novoNo);
            novoNo.setNextNo(primeiroNo);
            primeiroNo = novoNo;
        };
        tamanhoLista++; 
    }

    public T removerInicio(){
        if(primeiroNo == null){
            System.out.println("Lista vazia!");
            return null;
        } 
        T temp = primeiroNo.getDado();
        if(primeiroNo == ultimoNo) {
            primeiroNo = null;
            ultimoNo = null;
        } else {
            primeiroNo = primeiroNo.getNextNo();
            primeiroNo.setPrevNo(null);
        }
        tamanhoLista--;
        return temp;
    }

    public void addFim(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            ultimoNo.setNextNo(novoNo);
            novoNo.setPrevNo(ultimoNo);
            ultimoNo = novoNo;
        }
        tamanhoLista++;   
    }

    public T removerFim(){
        if(ultimoNo == null){
            System.out.println("Lista vazia!");
            return null;
        }
        T temp = ultimoNo.getDado();
        if(primeiroNo == ultimoNo) {
            primeiroNo = null;
            ultimoNo = null;
        } else {
            ultimoNo = ultimoNo.getPrevNo();
            ultimoNo.setNextNo(null);
        }
        tamanhoLista--;
        return temp;
    }

    public void addAtIdx(T dado, int idx){
        if(idx > tamanhoLista){
            System.out.println("Indice fora do alcance!");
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
            aux1 = aux1.getNextNo();
            i++;
        }
        NoDuplo<T> aux2 = aux1.getNextNo();
        aux1.setNextNo(novoNo);
        aux2.setPrevNo(novoNo);
        novoNo.setNextNo(aux2);
        novoNo.setPrevNo(aux1);
        tamanhoLista++;
    }

    public T removeAtIdx(int idx){
        if(idx > tamanhoLista){
            System.out.println("Indice fora do alcance!");
            return null;
        }
        int i = 0;
        NoDuplo<T> aux = primeiroNo;
        while(i != idx){
            aux = aux.getNextNo();
            i++;
        }
        T temp = aux.getDado();
        aux.getPrevNo().setNextNo(aux.getNextNo());
        aux.getNextNo().setPrevNo(aux.getPrevNo());
        tamanhoLista--;
        return temp;
    }
}
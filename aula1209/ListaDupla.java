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
        while(aux != null){
            int idx = aux.getIndice();
            idx++;
            aux.setIndice(idx);
            aux = aux.getProximoNo();
        }
    }
    
    public void addInicio(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado, 0);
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

    public void addFinal(T dado){
        NoDuplo<T> novoNo = new NoDuplo<T>(dado, tamanho--);
        if(primeiroNo == null){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            ultimoNo.setProximoNo(novoNo);
            novoNo.setAnteriorNo(ultimoNo);
            ultimoNo = novoNo;
        }
        this.tamanho++;
    }
}
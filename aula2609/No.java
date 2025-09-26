public class No<T>{
    
    private T dado;
    private No<T> nextNo;
    private int indice;

    public No(T dado){
        this(dado, null);
    }

    public No(T dado, No<T> nextNo){
        this.dado = dado;
        this.nextNo = nextNo;
        this.indice = 0;
    }

    public T getDado() {
        return dado;
    }

    public void setDado(T dado) {
        this.dado = dado;
    }

    public No<T> getNextNo() {
        return nextNo;
    }

    public void setNextNo(No<T> nextNo) {
        this.nextNo = nextNo;
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }

    public String toString(){
        return "Dado: {" + getDado() + "}";
    }
}
public class NoDuplo<T>{
    
    private T dado;
    private NoDuplo<T> nextNo;
    private NoDuplo<T> prevNo;

    public NoDuplo(T dado){
        this(dado, null, null);
    }

    public NoDuplo(T dado, NoDuplo<T> nextNo, NoDuplo<T> prevNo){
        this.dado = dado;
        this.nextNo = nextNo;
        this.prevNo = prevNo;
    }

    public T getDado() {
        return dado;
    }

    public void setDado(T dado) {
        this.dado = dado;
    }

    public NoDuplo<T> getNextNo() {
        return nextNo;
    }

    public NoDuplo<T> getPrevNo(){
        return prevNo;
    }

    public void setNextNo(NoDuplo<T> nextNo) {
        this.nextNo = nextNo;
    }

    public void setPrevNo(NoDuplo<T> prevNo) {
        this.prevNo = prevNo;
    }

    @Override
    public String toString(){
        return "Dado: {" + getDado() + "}";
    }
}
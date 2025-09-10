class Main{
    public static void main(String[] args) {
        
        Lista<Integer> list = new Lista<Integer>("integers");

        list.addInicio(1);
        list.addFim(2);
        list.addAtIdx(123, 1);
        list.removeAtIdx(1);
        list.imprimirLista();

    }
}
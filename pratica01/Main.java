class Main{
    public static void main(String[] args) {
        
        Pilha<String> pilha1 = new Pilha<String>("Linguages de Programação");

        pilha1.push("Brainfuck");
        pilha1.push("HolyC");
        pilha1.push("Chicken");
        
        pilha1.pop();

        pilha1.push("Chef");
        pilha1.push("Julia");
        pilha1.imprimirPilha();
    }
}
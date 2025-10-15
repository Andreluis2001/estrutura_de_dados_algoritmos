public class ArvoreAVL {

    private No raiz;

    public ArvoreAVL() {
        this.raiz = null;
    }


    public void inserir(int dado) {
        this.raiz = inserirNo(this.raiz, dado);
    }

    private int getAltura(No no) {
        if (no == null) {
            return 0;
        }
        return no.getAltura();
    }

    
    
    private int maximo(int a, int b) {
        return Math.max(a, b);
    }

    
    private int fatorDeBalanceamento(No no) {
        if (no == null) {
            return 0;
        }
        return getAltura(no.getEsquerda()) - getAltura(no.getDireita());
    }

    private No rotacaoDireita(No y) {
        No x = y.getEsquerda();
        No T2 = x.getDireita();

        x.setDireita(y);
        y.setEsquerda(T2);

        y.setAltura(maximo(getAltura(y.getEsquerda()), getAltura(y.getDireita())) + 1);
        x.setAltura(maximo(getAltura(x.getEsquerda()), getAltura(x.getDireita())) + 1);

        return x;
    }

    
    private No rotacaoEsquerda(No x) {
        No y = x.getDireita();
        No T2 = y.getEsquerda();

        y.setEsquerda(x);
        x.setDireita(T2);

        x.setAltura(maximo(getAltura(x.getEsquerda()), getAltura(x.getDireita())) + 1);
        y.setAltura(maximo(getAltura(y.getEsquerda()), getAltura(y.getDireita())) + 1);

        return y;
    }


    
    private No inserirNo(No no, int dado) {
        if (no == null) {
            return new No(dado);
        }

        if (dado < no.getDado()) {
            no.setEsquerda(inserirNo(no.getEsquerda(), dado));
        } else if (dado > no.getDado()) {
            no.setDireita(inserirNo(no.getDireita(), dado));
        } else {
            return no;
        }

        no.setAltura(1 + maximo(getAltura(no.getEsquerda()), getAltura(no.getDireita())));

        int balanceamento = fatorDeBalanceamento(no);

        if (balanceamento > 1 && dado < no.getEsquerda().getDado()) {
            return rotacaoDireita(no);
        }

        if (balanceamento < -1 && dado > no.getDireita().getDado()) {
            return rotacaoEsquerda(no);
        }

        if (balanceamento > 1 && dado > no.getEsquerda().getDado()) {
            no.setEsquerda(rotacaoEsquerda(no.getEsquerda()));
            return rotacaoDireita(no);
        }

        if (balanceamento < -1 && dado < no.getDireita().getDado()) {
            no.setDireita(rotacaoDireita(no.getDireita()));
            return rotacaoEsquerda(no);
        }

        return no;
    }

    public void imprimirPreOrdem() {
        imprimirPreOrdem(this.raiz);
        System.out.println(); 
    }

    private void imprimirPreOrdem(No no) {
        if (no != null) {
            System.out.print(no.getDado() + " ");
            imprimirPreOrdem(no.getEsquerda());
            imprimirPreOrdem(no.getDireita());
        }
    }

    public void imprimirEmOrdem() {
        imprimirEmOrdem(this.raiz);
        System.out.println(); 
    }

    private void imprimirEmOrdem(No no) {
        if (no != null) {
            imprimirEmOrdem(no.getEsquerda());
            System.out.print(no.getDado() + " ");
            imprimirEmOrdem(no.getDireita());
        }
    }

    public void imprimirPosOrdem() {
        imprimirPosOrdem(this.raiz);
        System.out.println(); 
    }

    private void imprimirPosOrdem(No no) {
        if (no != null) {
            imprimirPosOrdem(no.getEsquerda());
            imprimirPosOrdem(no.getDireita());
            System.out.print(no.getDado() + " ");
        }
    }
}
interface MetodoPagamento {
    void realizarPagamento(double valor);
}

class CartaoCredito implements MetodoPagamento {

    String numeroCartao;

    public CartaoCredito(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado com Cartão de Crédito.");
    }
}

class Boleto implements MetodoPagamento {

    String codigoBarra;

    public Boleto(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado com Boleto.");
    }
}

class Pix implements MetodoPagamento {

    String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado com Pix.");
    }
}

class ProcessadorPagamento {

    public static void processar(MetodoPagamento metodo, double valor) {
        metodo.realizarPagamento(valor);
    }
}

public class Lista_XIV {

    public static void main(String[] args) {

        CartaoCredito c = new CartaoCredito("1234");
        Boleto b = new Boleto("999999");
        Pix p = new Pix("minhachave");

        ProcessadorPagamento.processar(c, 150.75);
        ProcessadorPagamento.processar(b, 499.00);
        ProcessadorPagamento.processar(p, 25.50);
    }
}

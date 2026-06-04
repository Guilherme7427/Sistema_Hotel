package entities.classes.pagamento;

public class Cartao {
    private String num;
    public Cartao(String num) { this.num = num; }
    public boolean verificarCartao() { return num.length() == 16; }
}
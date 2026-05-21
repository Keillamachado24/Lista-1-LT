package questao1LT;


 public class Main {
    public static void main(String[] args) {

        Conta conta = new Conta(100);    // conta com saldo inicial
        CaixaEletronico caixa = new CaixaEletronico(5);   // caixa com 5 notas de 10

        caixa.realizarSaque(conta, 80);  //tenta  realizar o saque

        System.out.println("Saldo atual: " + conta.getSaldo());  //mostrando o saldo final

    }

}
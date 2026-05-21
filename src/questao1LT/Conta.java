package questao1LT;

public class Conta {

    double saldo;

    public Conta(double saldo){
        this.saldo = saldo;

    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo){ //ver se o saldo é menor que o valor pedido

            throw new SaldoInsuficienteException("Saldo insuficiente"); //mostra erro de saldo insuficiente
        }
    saldo -= valor; //aqui está tirando o valor do saldo
}

public void depositar(double valor){ //aqui devolve dinheiro para a conta se acontecer erro
        saldo += valor;


    }

    public double getSaldo(){  //irá mostrar saldo atual
        return saldo;
    }
}

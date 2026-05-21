package questao1LT;


//exceção para saldo insuficiente


public class SaldoInsuficienteException extends Exception{

    public SaldoInsuficienteException(String mensagem){
        super(mensagem);
    }
}

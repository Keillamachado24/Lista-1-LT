package questao3LT;


//exceção para patinete ocupado
public class VeiculoOcupadoException extends Exception {

    public  VeiculoOcupadoException(String mensagem) {
        super(mensagem);
    }
}

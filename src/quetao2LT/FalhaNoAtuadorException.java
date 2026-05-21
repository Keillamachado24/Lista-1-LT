package quetao2LT;

// exceção para falha do ventilador
public class FalhaNoAtuadorException extends Exception{

    public FalhaNoAtuadorException(String mensagem){
        super(mensagem);
    }
}

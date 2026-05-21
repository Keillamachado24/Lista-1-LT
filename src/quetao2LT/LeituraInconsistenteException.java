package quetao2LT;


// exceção para erro do sensor
public class LeituraInconsistenteException extends Exception {

    public LeituraInconsistenteException(String mensagem){
        super(mensagem);
    }
}

package questao4LT;

//exceção para livro já emprestado
public class EmprestimoInvalidoException extends Exception {

    public EmprestimoInvalidoException(String mensagem ) {
        super(mensagem);
    }
}

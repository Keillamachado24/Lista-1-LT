package questao4LT;

public class Livro {

    //atributos do livro
    int id;
    String titulo;
    String autor;
    boolean estaEmprestado;


    public Livro(int id, String titulo, String autor) { // construtor

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;

        this.estaEmprestado = false; //começa disponivel
    }

}



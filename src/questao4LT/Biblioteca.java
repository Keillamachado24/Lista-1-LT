package questao4LT;

import java.util.ArrayList;

public class Biblioteca {

    ArrayList<Livro> livros = new ArrayList<>();

    int limite = 100;

    public void adicionarLivro(Livro livro) throws LimiteAcervoException { //aqui adiciona livro

        if (livros.size() >= limite) {

            throw new LimiteAcervoException("limite do acervo atingido");

        }

        livros.add(livro);

        System.out.println("livro adicionado");

    }

    public Livro buscarLivro(int id) throws LivroNaoEncontradoException {  //busca livro pelo id
        for (Livro livro : livros ) {

            if (livro.id == id) {
                return livro;
            }
        }

        throw new LivroNaoEncontradoException("livro não encontrado");
    }

    public void emprestarLivro(int id)   //realiza emprestimo
        throws LivroNaoEncontradoException, EmprestimoInvalidoException {

        Livro livro = buscarLivro(id);

        if (livro.estaEmprestado) {

            throw new EmprestimoInvalidoException("o livro já está emprestado");
        }

        livro.estaEmprestado = true;

        System.out.println("livro emprestado com sucesso");
    }

    public void devolverLivro(int id) throws LivroNaoEncontradoException { //devolve livro

        Livro livro = buscarLivro(id);

        livro.estaEmprestado = false;
        System.out.println("livro devolvido");
    }
}

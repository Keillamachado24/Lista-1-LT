package questao4LT;

public class Main {

    public static void main(String[] args){

        Biblioteca biblioteca = new Biblioteca();

        try {

            //adiciona livro
            Livro livro1 = new Livro(1, "É Assim que Acaba", "Colleen Hoover");

            biblioteca.adicionarLivro(livro1);

            biblioteca.emprestarLivro(1); //primeiro emprestimo

        } catch (LimiteAcervoException e)   {

            System.out.println(e.getMessage());

        } catch (LivroNaoEncontradoException e) {

            System.out.println(e.getMessage());


        } catch (EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());


        } finally {

            System.out.println("sessão de atendimento finalizada");
        }

        try {


            biblioteca.emprestarLivro(1); // tenta emprestar novamente

        } catch (LivroNaoEncontradoException e) {

            System.out.println(e.getMessage());


        } catch (EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("sessão de atendimento finalizada");
        }

        try {

            biblioteca.buscarLivro(99); // busca livro inexistente

        } catch (LivroNaoEncontradoException e) {

            System.out.println(e.getMessage());
        }
    }
}

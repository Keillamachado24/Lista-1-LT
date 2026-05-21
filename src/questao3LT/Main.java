package questao3LT;

public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario("Keilla"); //cria usuario

        Patinete patinete = new Patinete(15, false); //cria patinete

        SistemaAluguel sistema = new SistemaAluguel(); //cria sistema

        sistema.destravarPatinete(patinete, usuario); //tenta destravar
    }
}

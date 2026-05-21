package questao3LT;

public class SistemaAluguel {

    boolean cronometroIniciado = false;  //controla o cronômetro

    public void destravarPatinete(Patinete patinete, Usuario usuario){ //metodo para destravar patinete

        try{

            patinete.verificarBateria(); //ver bateria

            patinete.verificarUso(); //ver se esta ocupado

            System.out.println("patinete destravado para " + usuario.nome); // libera patinete

            iniciarCronometro(); //inicia cobranca


        } catch (BateriaFracaException e) {

            System.out.println(e.getMessage()); //mostra erro da bateria

        } catch (VeiculoOcupadoException e) {

            System.out.println(e.getMessage()); //mostra erro de ocupação
        }
    }

    //inicia cronometro
    public  void  iniciarCronometro() {

        cronometroIniciado = true;

        System.out.println("cronometro iniciado");
    }


}

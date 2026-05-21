package quetao2LT;

public class Estufa {

    public void monitorar(SensorTemperatura sensor) {  // metodo que monitora temperatura

        try {

            double temp = sensor.lerTemperatura();  //le temperatura do sensor


            System.out.println("Temperatura atual: " + temp);

            if (temp > 30) {  //ver se esta quente

                ligarVentilador(); //tenta ligar o ventilador

            }

            else if (temp < 15){ //ver se esta frio


                ligarAquecedor();

            } else {

                System.out.println("Temperatura normal");
            }

        } catch (LeituraInconsistenteException e) {

            System.out.println(e.getMessage()); //mostra erro do sensor

        } catch (FalhaNoAtuadorException e){
            System.out.println(e.getMessage()); //mostra erro no ventilador


        } finally {
            System.out.println("Log atualizado no sistema");  //executa sempre
        }
    }


    public void ligarVentilador() throws FalhaNoAtuadorException {  //metodo do ventilador
        boolean funcionando = false;

        if (!funcionando) { //verifica se nao funciona

            throw new FalhaNoAtuadorException("falha ao ligar o ventilador");
        }

        System.out.println("ventilador ligado");
    }

    public void ligarAquecedor() {  //metodo do aquecedor

        System.out.println("aquecedor ligado");
    }

}



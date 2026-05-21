package quetao2LT;

public class Main {

    public static void main(String[] args){
        SensorTemperatura sensor = new SensorTemperatura(35); //cria sensor

        Estufa estufa = new Estufa(); //cria objeto da estufa

        estufa.monitorar(sensor); // inicia monitoramento
    }
}

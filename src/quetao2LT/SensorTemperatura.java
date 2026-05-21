package quetao2LT;

public class SensorTemperatura {

    double temperatura;  //aqui guarda a temperatura

    public SensorTemperatura(double temperatura){  //construtor
        this.temperatura = temperatura;
    }

    public double lerTemperatura() throws LeituraInconsistenteException {   //ler a temperatura

        if  (temperatura > 100 | temperatura < -50) {  // ver se o valor é impossivel

            throw new LeituraInconsistenteException("leitura inconsistente do sensor"); //mostra o erro

        }
        return temperatura; //retorna a temperatura normal
        }
    }


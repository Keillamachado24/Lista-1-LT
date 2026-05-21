package questao3LT;

public class Patinete {

    int bateria;  //aqui é o nivel da bateria
    boolean ocupado;  //ver se esta ocupado

    public Patinete(int bateria, boolean ocupado ) {  //construtor
        this.bateria = bateria;
        this.ocupado = ocupado;
    }

    public void verificarBateria() throws BateriaFracaException {  //ver bateria do patinete
        if (bateria < 20) {  //se a bateria for menor que 20

            throw new BateriaFracaException("bateria fraca"); //lança o erro
        }

    }

    public void verificarUso()  throws  VeiculoOcupadoException { //verifica s já esta em uso

        if (ocupado) {

            throw new VeiculoOcupadoException("patinete já está em uso"); //lança erro
        }
    }
}

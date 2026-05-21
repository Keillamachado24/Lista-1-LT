package questao1LT;

public class CaixaEletronico {

    int notas10;  //quantidade de notas de 10 disponiveis

    public CaixaEletronico(int notas10){  //construtor
        this.notas10 = notas10;
    }

    public void realizarSaque(Conta conta, double valor){  //aqui é o metodo principal de saque
        try {
            conta.sacar(valor);   //aqui tenta sacar o valor da conta

            int quantidadeNotas = (int) valor / 10;     //calcula quantas notas irão ser usadas
            if (quantidadeNotas > notas10){        //verifica se tem notas suficientes
                throw new FaltaCedulasException("Falta de cedulas");
            }

            notas10 -= quantidadeNotas;     //remove as notas usadas

            System.out.println("Saque realizado com sucesso");
        } catch (SaldoInsuficienteException e ){

            System.out.println(e.getMessage());  //mostra a mensagem de erro

        } catch (FaltaCedulasException e){
            conta.depositar(valor);     //devolve o dinheiro para a conta

            System.out.println(e.getMessage());
            System.out.println("Valor devolvido para a conta" );
        }
    }
}

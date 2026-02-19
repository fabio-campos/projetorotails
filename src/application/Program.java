package application;

import entities.Entrega;
import entities.Moto;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[]ar){

        String nomeMoto;
        double consumoCombustivel;
        double precoCombustivel;
        double precoOleo;
        double precoRelacao;
        double lucroTotal = 0.0;

        double kmTotalDia = 0.0;
        double gastoGasolinaDia = 0.0;
        double gastoOleoDia = 0.0;
        double gastoRelacaoDia = 0.0;
        double valorEntregasDia = 0.0;

        int quantidadeEntregas;

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.printf("%nBem vindo entregador! :)%nAqui no Rotails você vê o que realmente ganhou em cada rota.%nSem estimativas. Sem ilusão. Só o valor real.%n%n");

        System.out.print("Qual é o modelo da sua moto? ");

        nomeMoto = sc.nextLine();

        System.out.print("Quantas entregas você fez hoje? ");

        quantidadeEntregas = sc.nextInt();

        System.out.print("Sua moto roda quantos KM com 1 litro de combustivel? ");

        consumoCombustivel = sc.nextDouble();

        System.out.print("Qual é o preço do combustivel na sua cidade? ");

        precoCombustivel = sc.nextDouble();

        System.out.print("Quanto você paga na troca de óleo da sua moto? ");

        precoOleo = sc.nextDouble();

        System.out.print("Quanto você paga no kit relação da sua moto? ");

        precoRelacao = sc.nextDouble();

        Moto motoEntregador = new Moto(nomeMoto, consumoCombustivel, precoOleo, precoRelacao);

        Entrega[] entregasDoDia = new Entrega[quantidadeEntregas];

            for (int i = 0; i < quantidadeEntregas; i++){
                System.out.printf("%nInsira os dados da entrega [%s]%n%n", (i+1));
                System.out.println("Quanto você recebeu por essa entrega? ");

                double valorEntrega = sc.nextDouble();

                System.out.println("Quantos KM você rodou pra fazer essa entrega? ");

                double kmEntrega = sc.nextDouble();

                entregasDoDia[i] = new Entrega(motoEntregador, kmEntrega, valorEntrega, precoCombustivel);

                motoEntregador.atualizarQuilometragem(kmEntrega);
            }

            for (int i = 0; i < quantidadeEntregas;  i++){
                lucroTotal += entregasDoDia[i].calcularLucro();
                kmTotalDia += entregasDoDia[i].getKmEntrega();
                gastoGasolinaDia += motoEntregador.calcularCustoGasolina(precoCombustivel,entregasDoDia[i].getKmEntrega());
                gastoOleoDia += motoEntregador.calcularCustoOleo(entregasDoDia[i].getKmEntrega());
                gastoRelacaoDia += motoEntregador.calcularCustoRelacao(entregasDoDia[i].getKmEntrega());
                valorEntregasDia += entregasDoDia[i].getGanhoEntrega();
            }

        System.out.printf("Hoje você rodou %.2f km com sua %s%nGanhou o total de R$ %.2f (Valor bruto)%n%nGasto com gasolina: R$ %.2f%nGasto com óleo: R$ %.2f%nGasto com relação: R$ %.2f%n%nLucro do dia: R$ %.2f (Liquido)", kmTotalDia, nomeMoto, valorEntregasDia, gastoGasolinaDia, gastoOleoDia, gastoRelacaoDia, lucroTotal);

        sc.close();
    }
}
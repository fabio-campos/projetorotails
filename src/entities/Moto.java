package entities;

public class Moto {

    public final double VIDA_UTIL_OLEO = 1000.00;
    public final double VIDA_UTIL_RELACAO = 20000.00;

    public String nomeMoto;
    public double consumoMedio;
    public double precoOleo;
    public double precoRelacao;
    private double custoOleo;
    private double custoRelacao;
    private double custoGasolina;
    private double kmTotalMoto;
    private double kmUltimaTrocaOleo;
    private double kmUltimaTrocaRelacao;


        public Moto (String nomeMoto, double consumoMedio, double precoOleo, double precoRelacao){
            this.nomeMoto = nomeMoto;
            this.consumoMedio = consumoMedio;
            this.precoOleo = precoOleo;
            this.precoRelacao = precoRelacao;

            this.kmTotalMoto = 0.0;
            this.kmUltimaTrocaOleo = 0.0;
            this.kmUltimaTrocaRelacao = 0.0;
        }

        public double getCustoOleo(){
            return this.custoOleo;
        }

        public double getCustoRelacao(){
            return this.custoRelacao;
        }

        public double getCustoGasolina(){
            return this.custoGasolina;
        }

        public void atualizarQuilometragem(double km){
            kmTotalMoto += km;
            alertaTrocaOleo();
            alertaTrocaRelacao();
        }

        public void alertaTrocaOleo(){
            if (kmTotalMoto - kmUltimaTrocaOleo >= VIDA_UTIL_OLEO){
                System.out.println("ATENÇÃO! Hora de trocar o óleo da sua moto");
            }
        }

        public void resetarAlertaoleo(){
            kmUltimaTrocaOleo = kmTotalMoto;
        }

        public void alertaTrocaRelacao(){
            if (kmTotalMoto - kmUltimaTrocaRelacao >= VIDA_UTIL_RELACAO){
                System.out.println("ATENÇÃO! Hora de trocar seu kit relação");
            }
        }

        public void resetarAlertaRelacao(){
            kmUltimaTrocaRelacao = kmTotalMoto;
        }
        public double calcularCustoOleo (double km){
            return precoOleo / VIDA_UTIL_OLEO * km;
        }
        public double calcularCustoRelacao (double km){
            return precoRelacao / VIDA_UTIL_RELACAO * km;
        }
        public double calcularCustoGasolina (double precoLitro, double km){
            return precoLitro / consumoMedio * km;
        }

        public double calcularGastos(double km, double precoLitro) {
             custoOleo = calcularCustoOleo(km);
             custoRelacao = calcularCustoRelacao(km);
             custoGasolina = calcularCustoGasolina(precoLitro, km);
            return custoOleo + custoRelacao + custoGasolina;
    }

}

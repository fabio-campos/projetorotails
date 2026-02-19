package entities;

public class Entrega {

    private Moto modeloDaMoto;
    private double kmEntrega;
    private double ganhoEntrega;
    private double precoLitro;

    public Entrega(Moto modeloDaMoto, double kmEntrega, double ganhoEntrega, double precoLitro) {
        this.modeloDaMoto = modeloDaMoto;
        this.kmEntrega = kmEntrega;
        this.ganhoEntrega = ganhoEntrega;
        this.precoLitro = precoLitro;
    }

        public double getPrecoGasolina(){
            return this.precoLitro;
    }

        public double getKmEntrega(){
            return this.kmEntrega;
    }

        public double getGanhoEntrega(){
            return this.ganhoEntrega;
    }

        public double calcularLucro(){
                return ganhoEntrega - modeloDaMoto.calcularGastos(kmEntrega, precoLitro);
    }
}


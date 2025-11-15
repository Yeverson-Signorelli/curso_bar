package desafio_bar;

public class Bar {

    private char sexo;
    private int qtdCervejas;
    private int qtdRefrigerantes;
    private int qtdEspetinhos;

    public Bar(char sexo, int qtdCervejas, int qtdRefrigerantes, int qtdEspetinhos) {
        this.sexo = sexo;
        this.qtdCervejas = qtdCervejas;
        this.qtdRefrigerantes = qtdRefrigerantes;
        this.qtdEspetinhos = qtdEspetinhos;
    }

    public double calcularConsumo() {
        double total = 0.0;
        total += qtdCervejas * 5.0;
        total += qtdRefrigerantes * 3.0;
        total += qtdEspetinhos * 7.0;
        return total;
    }

    public double calcularIngresso() {
        if (sexo == 'M') {
            return 10.0;
        } else {
            return 8.0;
        }
    }

    public double calcularCouvert() {
        double consumo = calcularConsumo();
        if (consumo > 30.0) {
            return 0.0;
        }
        return 4.0;
    }

    public double calcularTotal() {
        return calcularConsumo() + calcularCouvert() + calcularIngresso();
    }
}

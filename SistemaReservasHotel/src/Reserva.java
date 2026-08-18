public class Reserva {
    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;


    public Reserva(
            String nomeHospede,
            String tipoQuarto,
            int numeroDias,
            double valorDiaria
    ) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        setNumeroDias(numeroDias);
        setValorDiaria(valorDiaria);
    }


    public String getNomeHospede() {
        return nomeHospede;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public int getNumeroDias() {
        return numeroDias;

    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public void setNumeroDias(int numeroDias) {

        if (numeroDias < 1) {
            System.out.println("Número de dias inválido!");
        } else {
            this.numeroDias = numeroDias;
        }
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            System.out.println("Valor inválido!");
        } else {
            this.valorDiaria = valorDiaria;
        }
    }

    public double calcularValorTotal() {
        return numeroDias * valorDiaria;
    }

    @Override
    public String toString() {
        return "Nome: " + nomeHospede + "\nQuarto: " + tipoQuarto +
                "\nDias: " + numeroDias + "\nValor da diária: R$"
                + valorDiaria + "\nValor total: R$" + calcularValorTotal();

    }



}

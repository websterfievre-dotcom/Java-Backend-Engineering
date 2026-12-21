package hotel;

import java.util.Locale;

public class Reserva {
    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        setNomeHospede(nomeHospede);
        setTipoQuarto(tipoQuarto);
        setNumeroDias(numeroDias);
        setValorDiaria(valorDiaria);
    }

    public String getNomeHospede() {
        return this.nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = textoObrigatorio(nomeHospede, "Informe o nome do hóspede.");
    }

    public String getTipoQuarto() {
        return this.tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = textoObrigatorio(tipoQuarto, "Informe o tipo do quarto.");
    }

    public int getNumeroDias() {
        return this.numeroDias;
    }

    public void setNumeroDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException("A estadia deve ter pelo menos 1 dia.");
        }
        this.numeroDias = numeroDias;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        if (!Double.isFinite(valorDiaria) || valorDiaria <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero e finito.");
        }
        this.valorDiaria = valorDiaria;
    }

    public double calcularValorTotal() {
        return this.numeroDias * this.valorDiaria;
    }

    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("pt-BR"),
                "Hóspede: %s | Quarto: %s | Dias: %d | Diária: %.2f | Total: %.2f",
                this.nomeHospede, this.tipoQuarto, this.numeroDias, this.valorDiaria, calcularValorTotal());
    }

    private static String textoObrigatorio(String texto, String mensagem) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return texto.strip();
    }
}

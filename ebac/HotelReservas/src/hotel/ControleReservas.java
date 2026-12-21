package hotel;

import java.util.Locale;

public class ControleReservas {
    private final Reserva[] reservas = new Reserva[10];
    private int quantidade;

    public int getQuantidade() {
        return this.quantidade;
    }

    public boolean estaCheio() {
        return this.quantidade == this.reservas.length;
    }

    public boolean adicionar(Reserva reserva) {
        if (reserva == null || estaCheio()) {
            return false;
        }
        this.reservas[this.quantidade] = reserva;
        this.quantidade++;
        return true;
    }

    public Reserva getReserva(int indice) {
        if (indice < 0 || indice >= this.quantidade) {
            throw new IndexOutOfBoundsException("Não há reserva nessa posição.");
        }
        return this.reservas[indice];
    }

    public Reserva[] buscarPorNome(String parteDoNome) {
        if (parteDoNome == null || parteDoNome.isBlank()) {
            return new Reserva[0];
        }
        String termo = parteDoNome.strip().toLowerCase(Locale.ROOT);
        int totalEncontrado = 0;
        for (int i = 0; i < this.quantidade; i++) {
            if (nomeContem(this.reservas[i], termo)) {
                totalEncontrado++;
            }
        }

        Reserva[] encontrados = new Reserva[totalEncontrado];
        int proximaPosicao = 0;
        for (int i = 0; i < this.quantidade; i++) {
            if (nomeContem(this.reservas[i], termo)) {
                encontrados[proximaPosicao++] = this.reservas[i];
            }
        }
        return encontrados;
    }

    public void ordenarPorDiasDecrescente() {
        // Inserção: desloca as estadias menores sem visitar posições vazias.
        for (int i = 1; i < this.quantidade; i++) {
            Reserva atual = this.reservas[i];
            int anterior = i - 1;
            while (anterior >= 0 && this.reservas[anterior].getNumeroDias() < atual.getNumeroDias()) {
                this.reservas[anterior + 1] = this.reservas[anterior];
                anterior--;
            }
            this.reservas[anterior + 1] = atual;
        }
    }

    private static boolean nomeContem(Reserva reserva, String termo) {
        return reserva.getNomeHospede().toLowerCase(Locale.ROOT).contains(termo);
    }
}

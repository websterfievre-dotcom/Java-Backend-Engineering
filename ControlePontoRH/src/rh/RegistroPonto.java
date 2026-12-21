package rh;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/** Um registro descreve a jornada de um funcionário em uma única data. */
public final class RegistroPonto {
    private static final LocalTime PRIMEIRA_ENTRADA = LocalTime.of(6, 0);
    private static final LocalTime ULTIMA_SAIDA = LocalTime.of(22, 0);
    private static final Duration ALMOCO = Duration.ofHours(1);
    private static final Duration JORNADA_NORMAL = Duration.ofHours(8);

    private final LocalDate data;
    private final LocalTime entrada;
    private final LocalTime saida;
    private final Duration totalTrabalhado;

    RegistroPonto(LocalDate data, LocalTime entrada, LocalTime saida) {
        if (data == null || entrada == null || saida == null) {
            throw new IllegalArgumentException("Informe a data, a entrada e a saída.");
        }
        if (!saida.isAfter(entrada)) {
            throw new IllegalArgumentException("A saída deve ser depois da entrada, no mesmo dia.");
        }
        if (entrada.isBefore(PRIMEIRA_ENTRADA) || saida.isAfter(ULTIMA_SAIDA)) {
            throw new IllegalArgumentException("A jornada deve estar entre 06:00 e 22:00.");
        }

        Duration total = Duration.between(entrada, saida).minus(ALMOCO);
        if (total.isNegative()) {
            throw new IllegalArgumentException("O intervalo deve incluir pelo menos 1 hora de almoço.");
        }
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
        this.totalTrabalhado = total;
    }

    public LocalDate getData() { return data; }
    public Duration getTotalTrabalhado() { return totalTrabalhado; }

    public Duration getHorasExtras() {
        Duration extra = totalTrabalhado.minus(JORNADA_NORMAL);
        return extra.isNegative() ? Duration.ZERO : extra;
    }

    private static String formatar(Duration duracao) {
        return "%dh%02d".formatted(duracao.toHours(), duracao.toMinutesPart());
    }

    @Override
    public String toString() {
        return "%s | %s–%s | Trabalhadas: %s | Extras: %s".formatted(
                data, entrada, saida, formatar(totalTrabalhado), formatar(getHorasExtras()));
    }
}

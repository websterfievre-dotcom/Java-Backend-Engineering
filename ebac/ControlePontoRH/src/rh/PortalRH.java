package rh;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Mantém a lista em memória e verifica as regras antes de gravar. */
public final class PortalRH {
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private final List<PontoFuncionario> pontos = new ArrayList<>();

    public void adicionar(Funcionario funcionario) {
        if (buscar(funcionario.getId()) != null) {
            throw new IllegalArgumentException("Já existe um funcionário com esse ID.");
        }
        funcionarios.add(funcionario);
    }

    public List<Funcionario> listar() { return List.copyOf(funcionarios); }

    public Funcionario buscar(int id) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getId() == id) return funcionario;
        }
        return null;
    }

    public void remover(int id) {
        funcionarios.remove(exigirFuncionario(id));
        pontos.removeIf(ponto -> ponto.idFuncionario() == id);
    }

    public RegistroPonto registrar(int id, LocalDate data, LocalTime entrada, LocalTime saida) {
        Funcionario funcionario = exigirFuncionario(id);
        // Polimorfismo: o portal faz a mesma chamada para todos os cargos.
        if (!funcionario.podeBaterPonto()) {
            throw new IllegalArgumentException(funcionario.getCargo() + " não bate ponto.");
        }

        RegistroPonto registro = new RegistroPonto(data, entrada, saida);
        if (registro.getHorasExtras().compareTo(Duration.ofHours(funcionario.getLimiteHorasExtras())) > 0) {
            throw new IllegalArgumentException("Limite de " + funcionario.getLimiteHorasExtras()
                    + " horas extras por dia excedido para " + funcionario.getCargo() + ".");
        }
        for (PontoFuncionario ponto : pontos) {
            if (ponto.idFuncionario() == id && ponto.registro().getData().equals(data)) {
                throw new IllegalArgumentException("Já existe um registro para esse funcionário nessa data.");
            }
        }

        pontos.add(new PontoFuncionario(id, registro));
        return registro;
    }

    public List<RegistroPonto> listarPontos(int id) {
        exigirFuncionario(id);
        List<RegistroPonto> resultado = new ArrayList<>();
        for (PontoFuncionario ponto : pontos) {
            if (ponto.idFuncionario() == id) resultado.add(ponto.registro());
        }
        return List.copyOf(resultado);
    }

    private Funcionario exigirFuncionario(int id) {
        Funcionario funcionario = buscar(id);
        if (funcionario == null) throw new IllegalArgumentException("Funcionário não encontrado.");
        return funcionario;
    }

    private record PontoFuncionario(int idFuncionario, RegistroPonto registro) {}
}

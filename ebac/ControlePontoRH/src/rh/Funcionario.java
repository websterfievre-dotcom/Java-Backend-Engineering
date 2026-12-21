package rh;

/** Dados em comum e comportamento que cada cargo pode sobrescrever. */
public abstract class Funcionario {
    private final int id;
    private final String nome;

    protected Funcionario(int id, String nome) {
        if (id <= 0) throw new IllegalArgumentException("O ID deve ser positivo.");
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Informe o nome.");
        this.id = id;
        this.nome = nome.strip();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public abstract String getCargo();
    public abstract boolean podeBaterPonto();
    public abstract int getLimiteHorasExtras();

    @Override
    public String toString() {
        return id + " | " + nome + " | " + getCargo();
    }
}

final class Gerente extends Funcionario {
    Gerente(int id, String nome) { super(id, nome); }
    @Override public String getCargo() { return "Gerente"; }
    @Override public boolean podeBaterPonto() { return false; }
    @Override public int getLimiteHorasExtras() { return 0; }
}

final class Coordenador extends Funcionario {
    Coordenador(int id, String nome) { super(id, nome); }
    @Override public String getCargo() { return "Coordenador"; }
    @Override public boolean podeBaterPonto() { return true; }
    @Override public int getLimiteHorasExtras() { return 5; }
}

final class Analista extends Funcionario {
    Analista(int id, String nome) { super(id, nome); }
    @Override public String getCargo() { return "Analista"; }
    @Override public boolean podeBaterPonto() { return true; }
    @Override public int getLimiteHorasExtras() { return 3; }
}

final class Assistente extends Funcionario {
    Assistente(int id, String nome) { super(id, nome); }
    @Override public String getCargo() { return "Assistente"; }
    @Override public boolean podeBaterPonto() { return true; }
    @Override public int getLimiteHorasExtras() { return 3; }
}

final class Estagiario extends Funcionario {
    Estagiario(int id, String nome) { super(id, nome); }
    @Override public String getCargo() { return "Estagiário"; }
    @Override public boolean podeBaterPonto() { return false; }
    @Override public int getLimiteHorasExtras() { return 0; }
}

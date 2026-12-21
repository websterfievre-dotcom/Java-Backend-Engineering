# Portal RH: controle de ponto

Exercício de Java para estudar herança, polimorfismo e regras de negócio. O menu cadastra, lista, busca e remove funcionários por ID, registra a jornada por data e lista os registros de cada funcionário. Tudo fica na memória e é apagado ao fechar. Não há banco de dados, Maven ou Spring Boot.

## Executar no Eclipse

1. Depois do pull, vá em **File → Import → General → Existing Projects into Workspace**.
2. Escolha a pasta `ControlePontoRH` e clique em **Finish**. Use JDK 17 ou superior (seu JDK 25 serve).
3. Abra `src/rh/Main.java` e escolha **Run As → Java Application**.

Para testar, execute `test/rh/PortalRHTeste.java` da mesma forma. A saída esperada é `Todos os testes do Portal RH passaram.`

No PowerShell, dentro desta pasta, também pode usar:

```powershell
javac -encoding UTF-8 -d out src/rh/*.java test/rh/PortalRHTeste.java
java -cp out rh.PortalRHTeste
java -cp out rh.Main
```

## Regras adotadas

- Registre a data no formato `AAAA-MM-DD` e os horários no formato `HH:mm`.
- A entrada não pode ser antes de 06:00; a saída não pode ser depois de 22:00 nem igual ou anterior à entrada. A jornada começa e termina no mesmo dia.
- O cálculo desconta **1 hora de almoço**. Como o enunciado não define a jornada normal, o projeto assume **8 horas trabalhadas**; só o que passar disso conta como hora extra. Um intervalo menor que uma hora é inválido.
- Analistas e assistentes têm limite de 3 horas extras no dia; coordenadores, 5. Gerentes e estagiários não registram ponto.
- Há apenas um registro por funcionário por dia. Ao remover um funcionário, seus registros em memória também são removidos.

## Para estudar

1. Leia `Funcionario.java`: cada cargo herda o ID e o nome, mas pode ter um comportamento diferente.
2. Veja `PortalRH.registrar()`: o portal chama `podeBaterPonto()` e `getLimiteHorasExtras()` sem testar o nome do cargo.
3. Leia `RegistroPonto.java`: ele usa `Duration` para calcular as horas com precisão de minutos.
4. Faça um teste pelo menu: cadastre um analista e registre **08:00 às 17:00**. O total é **8h00**, com **0h00 extras**. Tente registrar **06:00 às 18:01** em outro dia: o sistema deve recusar as **3h01 extras**.

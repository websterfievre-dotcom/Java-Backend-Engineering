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

## Enunciado

### Que tal praticar?

Sistemas de RH que controlam ponto e jornada de trabalho existem em praticamente toda empresa, e por trás deles há regras de negócio nada triviais: diferentes cargos têm diferentes limites de hora extra, alguns tipos de colaborador não registram ponto, e o sistema precisa impedir registros inconsistentes, como um horário de saída antes do horário de entrada. Modelar esse tipo de regra é uma das tarefas mais comuns para quem trabalha com back-end Java em sistemas corporativos.

Este é o segundo projeto prático do curso, e ele reúne o que você aprendeu sobre orientação a objetos — herança, polimorfismo e organização de classes — para resolver um problema de negócio completo, do início ao fim, dentro do console.

### O que você vai desenvolver com esse exercício

- Modelar diferentes tipos de funcionário usando herança e/ou polimorfismo
- Implementar validações de regras de negócio (limites de hora extra, janelas de horário permitidas)
- Gerenciar uma coleção de objetos em memória, com operações de adicionar, buscar, listar e remover
- Construir um fluxo de interação via console, com menu de opções e tratamento de entradas do usuário

### O contexto do desafio

Você deve construir um portal de RH que simula o registro de horas de trabalho de funcionários em um dia específico. O usuário do portal deve conseguir registrar a data, o horário de entrada e o horário de saída (descontando por padrão 1 hora de almoço) para diferentes tipos de funcionário.

**Regras de negócio:**

- O sistema deve dar boas-vindas ao usuário e mostrar as opções de ação disponíveis no console, permitindo criar funcionários de tipos específicos e registrar horários de entrada e saída nos dias desejados.
- Existem 5 tipos de funcionário que podem ser criados: gerente, coordenador, analista, assistente e estagiário.
- Gerentes e estagiários não batem ponto: se o usuário tentar registrar horário para esses tipos, o programa deve barrar a ação e informar o motivo.
- Todo funcionário deve ter, no mínimo, nome e id. O id é usado para buscar e remover o funcionário, e o usuário deve poder listar todos os registros de horas de um funcionário.
- Analistas e assistentes podem fazer no máximo 3 horas extras por dia; coordenadores, no máximo 5 horas extras por dia. O sistema deve impedir registros que ultrapassem esses limites.
- O sistema também deve impedir o registro quando o horário de saída for anterior ou igual ao de entrada, quando o horário de entrada for antes das 6h da manhã, ou quando o horário de saída for após as 22h.
- O cálculo de horas trabalhadas no dia deve sempre descontar 1 hora de almoço por padrão.

### O que deve ser entregue

- Um menu de console funcional, com boas-vindas e opções para criar funcionários, registrar horários e sair do programa
- As classes de funcionário (gerente, coordenador, analista, assistente, estagiário), estruturadas com herança e/ou polimorfismo
- A lógica de validação das regras de horas extras e de horário de entrada/saída
- As operações de adicionar, buscar, listar e remover funcionário por id, em uma lista mantida em memória

### Passo a passo

1. Modele as classes de funcionário, pensando em uma estrutura com herança e/ou polimorfismo que represente os 5 tipos existentes
2. Implemente o menu principal no console, com boas-vindas e as opções de ação disponíveis
3. Implemente a criação de funcionários, associando nome e id a cada um
4. Implemente a listagem, a busca por id e a remoção de funcionários
5. Implemente o registro de horário de entrada e saída, aplicando as validações de horário e de limite de horas extras conforme o tipo de funcionário
6. Bloqueie o registro de horário para gerentes e estagiários, exibindo a mensagem informando que esses tipos não batem ponto
7. Implemente o cálculo das horas trabalhadas no dia, descontando 1 hora de almoço por padrão
8. Adicione um comando para permitir a saída do portal

### Requisitos obrigatórios

Serão avaliados o funcionamento do menu, a modelagem correta dos tipos de funcionário, as validações de horário e de hora extra, e as operações de gerenciamento de funcionários (adicionar, buscar, listar, remover). Não é necessário persistir os dados em banco de dados ou arquivo — os dados podem (e devem) ser mantidos apenas em memória durante a execução do programa. Também não é necessário criar interface gráfica: toda a interação deve acontecer via console.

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

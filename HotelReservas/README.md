# Sistema de Controle de Reservas de Hotel

Aplicação Java de console para praticar orientação a objetos. Use JDK 17 ou superior, incluindo JDK 25. Não precisa de Maven, Spring Boot, banco de dados nem bibliotecas externas.

## Executar no Eclipse

1. Depois do pull, escolha **File → Import → General → Existing Projects into Workspace**.
2. Em **Select root directory**, selecione a pasta `HotelReservas`. Marque o projeto e clique em **Finish**.
3. Abra `src/hotel/HotelApp.java` e selecione **Run As → Java Application**. Digite no Console do Eclipse.
4. Para executar os testes, abra `tests/hotel/HotelReservasTest.java` e use **Run As → Java Application**.

## Executar no PowerShell

Dentro da pasta `HotelReservas`:

```powershell
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem src,tests -Recurse -Filter *.java).FullName
java -cp out hotel.HotelApp
java -cp out hotel.HotelReservasTest
```

## Enunciado

### Que tal praticar?

Este é o momento de juntar tudo que você aprendeu até aqui — orientação a objetos, vetores, laços, condicionais e boas práticas — em um projeto único e mais próximo do que se vê no mercado: um sistema de reservas. Softwares de reserva (hotéis, voos, eventos) estão entre as aplicações mais comuns do dia a dia de um desenvolvedor back-end, e mesmo em sua forma simplificada, este projeto já exige que você pense em organização de código, regras de negócio e fluxo de menu — exatamente como um sistema real.

Construir esse projeto do zero, sem um passo a passo tão fragmentado quanto os exercícios anteriores, também te aproxima da realidade do trabalho: você recebe uma especificação e precisa estruturar a solução por conta própria.

### O que você vai desenvolver com esse exercício

- Modelagem de uma classe de domínio (Reserva) com atributos, construtor, getters/setters e toString()
- Construção de um menu interativo usando switch-case
- Armazenamento de objetos em vetor fixo com controle de quantidade
- Implementação de busca (case-insensitive) e ordenação sobre uma coleção de objetos
- Validação de regras de negócio e organização do código em métodos auxiliares

### O contexto do desafio

Você vai desenvolver um sistema de controle de reservas de um hotel. O sistema deve permitir cadastrar novas reservas, listar todas as reservas feitas, buscar uma reserva pelo nome do hóspede e ordenar as reservas pela quantidade de dias hospedados, do maior para o menor. Tudo isso deve ser acessado por um menu principal no console.

### O que deve ser entregue

**Menu principal (switch-case)**, com as opções:

- Nova reserva
- Listar reservas
- Buscar reserva por nome do hóspede
- Ordenar reservas por número de dias (decrescente)
- Sair

**Cadastro de reserva**, lendo via Scanner:

- Nome do hóspede (String)
- Tipo do quarto (String) — por exemplo: "Standard", "Luxo", "Presidencial"
- Número de dias de estadia (int)
- Valor da diária (double)

**Armazenamento:**

- Vetor fixo de reservas (capacidade sugerida: 10)
- Contador controlando a quantidade de reservas cadastradas

**Listagem:**

- Exibição de todos os hóspedes cadastrados: nome, tipo do quarto, dias de estadia e valor total da reserva (dias × diária)
- Uso do método toString() da classe Reserva para montar essa exibição

**Busca:**

- Busca por parte do nome do hóspede, sem diferenciar maiúsculas de minúsculas

**Ordenação:**

- Ordenação do vetor de reservas pela quantidade de dias, do maior para o menor

**Classe Reserva**, com:

- Atributos: nomeHospede (String), tipoQuarto (String), numeroDias (int), valorDiaria (double)
- Construtor completo
- Getters e setters
- Método `double calcularValorTotal()`, que retorna o valor total da hospedagem
- Método toString(), mostrando todos os dados mais o valor total
- Validações: número de dias não pode ser menor que 1; valor da diária não pode ser negativo ou zero

**Opcional (extra):**

- Sobrecarga de construtor, permitindo cadastro apenas com nome e tipo de quarto

### Passo a passo

1. Crie a classe Reserva com os atributos, construtor completo, getters, setters, o método calcularValorTotal() e o toString()
2. Adicione as validações de dias (mínimo 1) e diária (maior que zero) dentro da própria classe ou no momento do cadastro
3. No método principal, crie o vetor fixo de reservas e a variável contadora de quantidade
4. Implemente o menu principal usando switch-case, com as 5 opções descritas
5. Implemente a opção "Nova reserva", lendo os dados via Scanner, validando-os e adicionando ao vetor
6. Implemente a opção "Listar reservas", percorrendo o vetor e exibindo cada reserva com toString()
7. Implemente a opção "Buscar reserva por nome", comparando o nome digitado (ignorando maiúsculas/minúsculas) com o nome de cada hóspede
8. Implemente a opção "Ordenar reservas por número de dias", reorganizando o vetor em ordem decrescente
9. Organize o código separando as ações em métodos auxiliares (um método para cada operação do menu, por exemplo)
10. Adicione comentários e cuide da indentação e dos nomes de variáveis
11. Teste todo o fluxo do programa, incluindo os casos de validação
12. Crie um repositório no GitHub, faça o commit do código e compartilhe o link no campo de entrega

### Requisitos obrigatórios

Você deve usar, ao longo do projeto, pelo menos uma estrutura condicional (if/else if/else, switch ou ternário) e pelo menos uma estrutura de repetição (for, while ou do-while), além de vetores para armazenar os objetos Reserva, encapsulamento e uso da palavra-chave `this`. O foco da avaliação está no funcionamento correto de cada uma das cinco opções do menu, na modelagem correta da classe Reserva e na organização do código. A sobrecarga de construtor é opcional e não é obrigatória para a nota. Não é necessário persistir os dados em banco — o vetor fixo em memória é suficiente.

## Teste manual

1. Escolha **1** e cadastre Ana Lima, Standard, 3 dias, diária 150.
2. Escolha **2** e veja o total **450,00**.
3. Escolha **3** e digite `LIMA` para encontrar Ana.
4. Cadastre outra reserva de 5 dias e escolha **4**: ela aparece antes da de Ana.
5. Tente cadastrar uma reserva com 0 dias ou diária 0: o cadastro deve ser recusado. Escolha **5** para sair.

## Ordem de estudo

- `Reserva.java`: dados e regras da própria reserva.
- `ControleReservas.java`: vetor, contador, busca e ordenação.
- `HotelApp.java`: lê os dados e aciona os métodos do menu.
- `HotelReservasTest.java`: treze verificações de regras, armazenamento e fluxo do console.

O programa aceita ponto ou vírgula decimal sem separador de milhares. Os dados são descartados ao fechar o programa. O tipo `double` foi mantido como pede a atividade; em um sistema financeiro real, valores monetários exigem uma representação decimal precisa.

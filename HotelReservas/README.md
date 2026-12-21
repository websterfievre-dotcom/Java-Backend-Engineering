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

Construir um sistema que cadastre, liste, busque e ordene reservas de hotel. O menu deve ser feito com `switch`, e o cadastro deve ler com `Scanner` o nome do hóspede, o tipo do quarto (por exemplo, Standard, Luxo ou Presidencial), o número de dias e o valor da diária. Use um vetor fixo de 10 objetos `Reserva` e um contador de posições ocupadas. Faça a busca por parte do nome sem diferenciar maiúsculas de minúsculas e ordene por dias do maior para o menor.

A classe `Reserva` deve ter os campos privados `nomeHospede` e `tipoQuarto` (String), `numeroDias` (int) e `valorDiaria` (double), construtor completo, getters, setters, `double calcularValorTotal()` e `toString()` com os dados e o total. Valide que dias ≥ 1 e diária > 0. O exercício deve usar condicionais, laços, vetores, encapsulamento e `this`. A sobrecarga de construtor é opcional e ficou de fora para evitar um objeto sem dias ou diária válidos.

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

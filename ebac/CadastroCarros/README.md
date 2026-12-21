# Cadastro de Carros

Exercício de Java de console. Cadastra até 50 carros em um vetor, lista os nomes e soma os preços. Não usa Maven, banco de dados ou bibliotecas externas.

## Executar no Eclipse

1. Faça pull da `main`. No Eclipse, abra **File → Import → General → Existing Projects into Workspace** e selecione a pasta `ebac/CadastroCarros`.
2. Com JDK 17 ou superior (o JDK 25 serve), abra `src/carros/CadastroCarrosApp.java` e escolha **Run As → Java Application**.
3. Para rodar os testes, execute `tests/carros/CadastroCarrosTeste.java` do mesmo jeito.

## Teste rápido

Digite `2`, depois cadastre **Fiat Uno** por `10000,20` e **Honda Fit** por `20000,35`. O programa deve mostrar os dois nomes, quantidade **2** e soma **30000,55**. Tente começar com `51`: o programa deve pedir um novo número, sem iniciar o cadastro.

Para estudar, comece pela classe `Carro` e depois veja os dois laços em `CadastroCarrosApp`: um preenche o vetor, o outro lê só as posições preenchidas. O preço usa `BigDecimal` para somar centavos sem arredondamento binário.

## Enunciado

### Que tal praticar?

Trabalhar com coleções de objetos é uma das tarefas mais comuns no dia a dia de um desenvolvedor back-end Java. Antes de usar estruturas mais avançadas como `ArrayList` ou repositórios de banco de dados, é essencial entender como um vetor (array) armazena e organiza múltiplas instâncias de uma mesma classe — é a base de tudo que vem depois, inclusive de como sistemas em produção guardam listas de pedidos, produtos ou clientes em memória antes de persistir os dados.

Neste exercício você vai simular exatamente isso: um cadastro de carros, com uma regra de negócio simples (limite de 50 carros) e uma exigência muito comum no mercado, que é agregar informações da coleção, como somar valores.

### O que você vai desenvolver com esse exercício

- Criação de objetos a partir de uma classe definida por você (Carro)
- Armazenamento de múltiplos objetos em um vetor
- Validação de uma regra de negócio (limite máximo de itens)
- Percorrer uma coleção para exibir dados e calcular totais

### O contexto do desafio

Você vai construir um pequeno sistema de cadastro de carros. O usuário informa quantos carros deseja cadastrar (respeitando um limite máximo de 50) e, para cada carro, digita os dados que você definir como atributos da classe (por exemplo, nome do modelo e preço). Ao final, o programa deve mostrar um resumo de tudo que foi cadastrado.

### O que deve ser entregue

- Classe Carro com os atributos que você escolher (deve incluir pelo menos nome e preço)
- Código que permite ao usuário criar até 50 objetos Carro, armazenados em um vetor
- Exibição, ao final da execução, do nome de todos os carros cadastrados, da quantidade total de carros criados e da soma do preço de todos eles
- Link do repositório no GitHub, compartilhado no campo de entrega da plataforma

### Passo a passo

1. Crie a classe Carro com os atributos que fizerem sentido para o exercício, incluindo nome e preço
2. No método principal, declare um vetor do tipo Carro com capacidade para 50 posições
3. Pergunte ao usuário quantos carros ele deseja cadastrar e impeça que esse número ultrapasse 50
4. Para cada carro, use o Scanner para ler os dados definidos e crie o objeto, guardando-o no vetor
5. Depois de cadastrar todos os carros, percorra o vetor e exiba o nome de cada um
6. Exiba a quantidade total de carros criados
7. Calcule e exiba a soma dos preços de todos os carros cadastrados
8. Suba o código em um repositório público no GitHub e compartilhe o link no campo de entrega

### Requisitos obrigatórios

O que será avaliado é a criação correta dos objetos, o uso do vetor para armazená-los, o respeito ao limite de 50 carros e o cálculo correto da soma dos preços. Não é necessário implementar edição ou remoção de carros, nem persistir os dados em banco — o foco aqui é a manipulação de objetos em memória usando um vetor.

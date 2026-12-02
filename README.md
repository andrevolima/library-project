# Sistema de Gerenciamento de Biblioteca

## Objetivo

Este projeto demonstra um sistema simples de biblioteca que mantém todos os dados em memória. Ele permite cadastrar livros e usuários, registrar empréstimos e devoluções e produzir consultas, relatórios e estatísticas.

O código foi escrito para estudo introdutório de Java. Não há banco de dados, interface gráfica, leitura de teclado, framework ou biblioteca externa.

## Linguagem e requisitos

- Java 17 ou superior
- API padrão do Java

O Java 17 é necessário porque o projeto usa o método `toList()` da API de Streams.

## Estrutura

- `Livro`: guarda identificador, título, autor e categoria.
- `Usuario`: guarda identificador, nome e matrícula.
- `Emprestimo`: relaciona um livro a um usuário e guarda as datas do empréstimo e da devolução.
- `Biblioteca`: mantém as listas e realiza as operações que alteram o estado do sistema.
- `RelatorioBiblioteca`: reúne consultas, cálculos e estatísticas que não alteram os dados recebidos.
- `Programa`: cadastra dados de exemplo e mostra os resultados no console.

## Como compilar e executar

No terminal, na pasta principal do projeto, execute no Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path out
javac -encoding UTF-8 -d out src/biblioteca/*.java
java -cp out biblioteca.Programa
```

Em Linux ou macOS, execute:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/biblioteca/*.java
java -cp out biblioteca.Programa
```

## Funcionalidades

- Cadastro de livros e usuários.
- Registro de empréstimos.
- Bloqueio de um novo empréstimo quando o livro já está emprestado.
- Registro de devolução e liberação do livro.
- Filtro de livros por categoria.
- Seleção de empréstimos ativos em atraso.
- Multa de R$ 2,00 por dia de atraso.
- Relatório apenas dos empréstimos ativos e atrasados.
- Quantidade de livros por categoria.
- Quantidade de empréstimos por usuário.
- Quantidade de empréstimos ativos.
- Quantidade de empréstimos ativos em atraso.
- Valor total das multas.
- Comparação entre uma contagem imperativa e uma contagem funcional.

## Programação orientada a objetos

Os atributos das classes são privados e acessados por getters. Um `Emprestimo` possui referências para um único `Livro` e um único `Usuario`. A `Biblioteca` mantém listas desses objetos. Somente a data efetiva de devolução precisa mudar depois da criação do empréstimo, por isso ela é alterada pelo método `registrarDevolucao`.

## Funções puras e Streams

O método `calcularMulta` recebe os dias de atraso e o valor diário e apenas devolve o resultado. Ele não muda objetos ou listas.

O filtro de livros por categoria usa `stream` e `filter`. A seleção de empréstimos atrasados também usa `stream` e `filter`.

O relatório de multas usa `filter` para selecionar empréstimos ativos e atrasados, `map` para transformar cada empréstimo em dias de atraso e depois em multa, e `reduce` para somar o total.

A versão funcional da contagem de empréstimos atrasados usa `filter`, `map` e `reduce`. A mesma contagem também existe em versão imperativa, com `for` e contador. A classe `Programa` imprime os dois resultados e mostra que são iguais.

## Imutabilidade nas consultas

Os métodos de consulta da `Biblioteca` devolvem novas listas. Assim, quem recebe os dados não consegue adicionar ou remover elementos das listas internas da biblioteca.

Os filtros criam novas listas e os cálculos apenas leem os objetos recebidos. As operações que mudam o estado ficam separadas na classe `Biblioteca`: cadastrar, emprestar e devolver.

## Demonstração

A classe `Programa` cria quatro livros, dois usuários e quatro empréstimos. Dois empréstimos ativos ficam atrasados, um é devolvido e um permanece dentro do prazo. Depois, o programa imprime livros por categoria, empréstimos atrasados, multas e todas as estatísticas solicitadas.

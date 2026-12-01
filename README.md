# StockFlow



\# StockFlow



Sistema de estoque feito em Java, executado pelo menu no terminal. Permite cadastrar produtos, consultar estoque e realizar entradas e saídas de estoque.



\## Funcionalidades



\- Cadastrar produtos

\- Listar produtos

\- Pesquisar produto por ID

\- Adicionar estoque

\- Retirar estoque

\- Consultar estoque baixo



\## Tecnologias



\- Java 21

\- Eclipse IDE

\- Git e GitHub



\## Conceitos aplicados



\- \*\*Encapsulamento:\*\* atributos privados na classe `Product`, com acesso controlado, para proteger os dados do produto.

\- \*\*Construtores:\*\* dentro da classe `Product`, para obrigar o usuário a criar um objeto já com valores iniciais e também traz organização dentro da classe.

\- \*\*ArrayList:\*\* dentro da classe `Main`, serve para guardar objetos já criados.

\- \*\*Scanner:\*\* dentro da classe `Main`, lê os dados digitados pelo usuário no terminal.

\- \*\*Switch case:\*\* dentro da classe `Main`, estrutura condicional que organiza as opções do menu e executa a escolhida pelo usuário.

\- \*\*Do while:\*\* dentro da classe `Main`, repete o menu até o usuário escolher sair.

\- \*\*Orientação a objetos:\*\* organização das classes, cada uma com sua responsabilidade.



\## Estrutura do projeto



\- `Product`: representa o produto, com seus atributos, construtores e acesso controlado aos dados (encapsulamento).

\- `Main`: faz a interação com o usuário, exibindo o menu, lendo os dados digitados, guardando os produtos em uma lista e executando a opção escolhida.

\- `Inventory`: classe criada para gerenciar o estoque, ainda em desenvolvimento.



\## Próximos passos



\- Desenvolver a classe `Inventory`, levando para ela a lista de produtos e a lógica do estoque que hoje está na `Main`

\- Integrar um banco de dados, para os dados não se perderem ao fechar o programa

\- Aplicar conceitos mais avançados de Java, como herança, polimorfismo, interface e tratamento de exceções, conforme o sistema precisar de novas funcionalidades

\- Continuar documentando o projeto e versionando com commits e branches ao longo do desenvolvimento

\- Migrar para Spring Boot

\- Criar uma interface web (site) para o sistema






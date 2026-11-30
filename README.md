# Grão da Serra

API REST de uma loja de cafés especiais, com cadastro de clientes, produtos e pedidos de um único produto por vez. O projeto usa Java 17, Spring Boot, Spring MVC, Spring Data JPA e H2.

## Executar a API

Instale o JDK 17 ou uma versão posterior. Extraia o ZIP e abra o terminal na pasta que contém o arquivo `pom.xml`. O Maven Wrapper baixa o Maven e as dependências na primeira execução.

Use o PowerShell no Windows.

```powershell
.\mvnw.cmd spring-boot:run
```

Use o terminal no macOS ou Linux.

```bash
sh ./mvnw spring-boot:run
```

A API responde em `http://127.0.0.1:8080`. O H2 cria o arquivo de banco em `data/` e mantém os registros entre reinicializações. Para encerrar o servidor, pressione Ctrl+C no terminal onde ele está em execução.

## Rotas

| Recurso | Criar | Listar | Consultar por ID | Excluir |
| --- | --- | --- | --- | --- |
| Cliente | POST /clientes | GET /clientes | GET /clientes/{id} | DELETE /clientes/{id} |
| Produto | POST /produtos | GET /produtos | GET /produtos/{id} | DELETE /produtos/{id} |
| Pedido | POST /pedidos | GET /pedidos | GET /pedidos/{id} | DELETE /pedidos/{id} |

A criação retorna `201 Created`, com o registro em JSON e seu caminho no cabeçalho `Location`. As consultas retornam `200 OK`. A exclusão retorna `204 No Content`. Entradas inválidas retornam `400 Bad Request` e IDs inexistentes retornam `404 Not Found`. A tentativa de excluir um cliente ou produto vinculado a um pedido retorna `409 Conflict`.

Um pedido referencia um cliente e um produto já cadastrados. A quantidade deve ser um inteiro positivo. O campo `estoque` representa a disponibilidade informada no cadastro do produto.

## Capturas no Postman

1. Com a API em execução, importe `postman/Grao-da-Serra.postman_collection.json` no aplicativo Postman. Se usar o Postman no navegador, escolha o Desktop Agent para acessar a API local.
2. Abra a coleção **Grão da Serra**. Na aba **Variables**, troque o valor de `nomeCliente` pelo seu nome seguido do RU, como pede o enunciado. Use exatamente o mesmo valor na situação fictícia do relatório.
3. Execute as requisições de **01 a 12**, uma por vez. Os três POSTs guardam os IDs nas variáveis da coleção para as requisições seguintes. Nas três últimas, exclua o pedido antes do cliente e do produto.
4. Para cada requisição, capture a tela com o método, a URL e o status da resposta. Nos POSTs, deixe visíveis o JSON enviado e o JSON retornado. Nas consultas, capture o JSON da resposta. Nas exclusões, o corpo da resposta fica vazio.
5. Insira as capturas nos espaços numerados do documento Word, preencha a capa e inclua o link do repositório. Exporte o documento final para PDF.

## Repositório

Crie um repositório na sua conta e envie o conteúdo da pasta que contém `pom.xml`, `src/`, `postman/`, `.mvn/`, `mvnw` e `mvnw.cmd`. Inclua `README.md` e `.gitignore`. Copie a URL do repositório para a seção 5 do relatório.

# Loja de Games - Backend

<br />

<div align="center">
   <h2>🎮 API de E-commerce para Loja de Games</h2>
</div>

<br /><br />

## 1. Descrição

A **Loja de Games** é um sistema focado no gerenciamento de um e-commerce voltado para o universo gamer. Ele atua no registro e organização do catálogo de jogos, consoles e acessórios, permitindo que cada item seja corretamente categorizado.

A principal vantagem da ferramenta é a capacidade de estruturar o fluxo de estoque e cadastro de produtos de forma padronizada. Com os dados centralizados, a gestão do catálogo ganha escalabilidade, garantindo que o catálogo da loja esteja sempre atualizado e disponível para futuras integrações com interfaces de carrinho de compras e sistemas de pagamento.

------

## 2. Sobre esta API

A API da Loja de Games é uma aplicação RESTful desenvolvida em Java utilizando o framework Spring Boot. Ela atua como o backend (motor de dados) do e-commerce, sendo responsável por processar e gerenciar todas as informações do catálogo de produtos. 

O núcleo da API é a implementação de um CRUD completo (Create, Read, Update e Delete) para as entidades principais, como `Categoria` e `Produto`. Do ponto de vista estrutural, a aplicação utiliza o Spring Data JPA e o Hibernate para realizar a persistência segura dos dados em um banco de dados MySQL. Além das operações básicas, a API dispõe de endpoints de busca personalizada (como busca por título ou descrição) que facilitam a filtragem dos dados, garantindo que o gerenciamento das informações comerciais seja feito de forma ágil e estruturada.

### 2.1. Principais Funcionalidades

1. **Gestão de Categorias:** Cadastro, leitura, atualização e exclusão de categorias (ex: Ação, RPG, Consoles, Periféricos).
2. **Gestão de Produtos:** Controle completo do catálogo de produtos, vinculados diretamente às suas respectivas categorias.
3. **Busca Personalizada:** Endpoints dedicados para buscar produtos por nome e categorias por descrição.
4. **Validação de Dados:** Integridade garantida nas requisições de criação e atualização.
5. **Relacionamento de Dados:** Associação mapeada entre categorias e produtos.

------

## 3. Diagrama de Classes

<div align="center">
    <p><i>(Adicione a imagem do Diagrama de Classes aqui)</i></p>
</div>

------

## 4. Diagrama Entidade-Relacionamento (DER)

<div align="center">
    <p><i>(Adicione a imagem do Diagrama Entidade-Relacionamento aqui)</i></p>
</div>

------

## 5. Tecnologias utilizadas

| Item                          | Descrição          |
| ----------------------------- | ------------------ |
| **Servidor**                  | Tomcat             |
| **Linguagem de programação**  | Java               |
| **Framework**                 | Spring Boot        |
| **ORM**                       | JPA e Hibernate    |
| **Banco de dados Relacional** | MySQL              |

------

## 6. Requisitos

<br />

Para executar os códigos localmente, você precisará:

- [Java JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- Banco de dados [MySQL](https://dev.mysql.com/downloads/)
- [STS](https://spring.io/tools) ou IDE de sua preferência
- [Insomnia](https://insomnia.rest/download) ou [Postman](https://www.postman.com/)

<br />

## 7. Como Executar o projeto no STS

<br />

### 7.1. Importando o Projeto

1. Clone o repositório do Projeto dentro da pasta do *Workspace* do STS:

```bash
git clone https://github.com/guitxc/loja_games.git
```

2. **Abra o STS** e selecione a pasta do *Workspace* onde você clonou o repositório.
3. No menu superior do STS, clique na opção: **File 🡲 Import...**
4. Na janela **Import**, selecione a opção: **Maven 🡲 Existing Maven Projects** e clique no botão **Next**.
5. Em **Root Directory**, clique em **Browse...** e selecione a pasta do projeto clonado.
6. Clique no botão **Finish** para concluir a importação e aguarde o download das dependências.

<br />

### 7.2. Executando o projeto

1. Na Guia **Boot Dashboard**, localize o projeto.
2. Selecione o projeto e clique no botão **Start or Restart** para iniciar a aplicação.
3. Acompanhe a inicialização do projeto no console do STS.
4. Verifique se o banco de dados foi criado corretamente no MySQL.
5. Utilize o [Insomnia](https://insomnia.rest/) ou o [Postman](https://www.postman.com/) para testar os endpoints em `http://localhost:8080`.

<br />

> [!TIP]
>
> Se o Swagger estiver configurado, ao acessar a URL `http://localhost:8080/swagger-ui/index.html` em seu navegador, a interface interativa será carregada automaticamente.

<br />

## 8. Como Executar os Testes no STS

### 8.1. **Localizando as Classes de Teste**

- No **Package Explorer**, navegue até a pasta `src/test/java`.
- Localize as classes que contém os testes (classes cujo nome terminam com a palavra **Test**).

<br />

### 8.2. **Executando os Testes**

- Clique com o botão direito sobre a classe de teste ou pasta do projeto.
- Selecione a opção `Run As > JUnit Test`.

<br />

### 8.3. **Verificando os Resultados**

- Ao executar, a guia **JUnit** mostrará os resultados dos testes (verde para sucesso, vermelho para falha).

<br />

## 9. Contribuição

<br />

Este repositório é parte do meu portfólio como desenvolvedor FullStack, mas dicas de código e melhorias são sempre bem-vindas! Fique à vontade para:

- Criar uma **issue**
- Enviar um **pull request**
- Compartilhar com colegas!

<br />

##  10. Contato

<br />

Desenvolvido por **Guilherme Sandoli**
- [GitHub: guitxc](https://github.com/guitxc)

Para dúvidas, sugestões ou colaborações, entre em contato via GitHub ou abra uma issue!

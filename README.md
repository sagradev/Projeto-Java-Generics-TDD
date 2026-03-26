# Projeto Java com Generics e TDD

Projeto desenvolvido com o objetivo de implementar uma camada de persistência e serviço genérica em Java, utilizando boas práticas de orientação a objetos, anotações customizadas, padrão Singleton e desenvolvimento orientado a testes (TDD).

---

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Arquitetura e Decisões Técnicas](#arquitetura-e-decisões-técnicas)
- [Como Executar](#como-executar)
- [Testes](#testes)

---

## Sobre o Projeto

O projeto implementa um sistema de cadastro de clientes utilizando uma arquitetura em camadas (DAO e Service) com suporte a **Generics**, permitindo que a lógica de CRUD seja reaproveitada para qualquer entidade de domínio sem duplicação de código.

---

## Tecnologias Utilizadas

- **Java 25**
- **JUnit 4** — framework de testes
- **Reflection API** — utilizada para leitura de anotações em tempo de execução

---

## Estrutura do Projeto

```
src/
├── main/java/
│   ├── anotacao/
│   │   └── TipoChave.java               # Anotação para marcar a chave primária da entidade
│   ├── domain/
│   │   ├── Persistente.java             # Interface base para todas as entidades
│   │   └── Cliente.java                 # Entidade de domínio
│   └── br/com/ggutierrez/
│       ├── dao/
│       │   ├── generics/
│       │   │   ├── IGenericDAO.java      # Interface genérica de DAO
│       │   │   ├── GenericDAO.java       # Implementação abstrata genérica de DAO
│       │   │   └── SingletonMap.java     # Simulação do banco de dados em memória
│       │   ├── IClienteDAO.java          # Interface específica de DAO para Cliente
│       │   └── ClienteDAO.java           # Implementação do DAO de Cliente
│       ├── services/
│       │   ├── generics/
│       │   │   ├── IGenericService.java  # Interface genérica de Service
│       │   │   └── GenericService.java   # Implementação abstrata genérica de Service
│       │   ├── IClienteService.java      # Interface específica de Service para Cliente
│       │   └── ClienteService.java       # Implementação do Service de Cliente
│       └── exception/
│           ├── TipoChaveNaoEncontradaException.java
│           └── DadosInvalidosException.java
└── test/java/br/com/ggutierrez/
    ├── dao/
    │   └── ClienteDaoMock.java           # Mock do DAO para testes
    ├── ClienteDAOTest.java
    └── ClienteServiceTest.java
```

---

## Arquitetura e Decisões Técnicas

### Generics com bounded type `<T extends Persistente>`

Tanto `IGenericDAO<T>` quanto `IGenericService<T>` utilizam um tipo genérico limitado a classes que implementam `Persistente`. Isso garante que apenas entidades de domínio válidas possam ser usadas, com segurança de tipos em tempo de compilação.

```java
public interface IGenericDAO<T extends Persistente> {
    Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException;
    void excluir(Long valor);
    void alterar(T entity) throws TipoChaveNaoEncontradaException;
    T consultar(Long valor);
    Collection<T> buscarTodos();
}
```

### Anotação `@TipoChave`

Anotação customizada utilizada para marcar o campo que representa a chave primária de uma entidade. O `GenericDAO` usa a **Reflection API** para localizar esse campo e invocar o getter correspondente em tempo de execução.

```java
public class Cliente implements Persistente {

    @TipoChave("getCpf")
    private Long cpf;
    // ...
}
```

### Padrão Singleton — `SingletonMap`

O `SingletonMap` garante que exista apenas uma instância do mapa em toda a aplicação, simulando um banco de dados em memória compartilhado entre todos os DAOs.

```java
public static SingletonMap getInstance() {
    if (singletonMap == null) {
        singletonMap = new SingletonMap();
    }
    return singletonMap;
}
```

### Hierarquia de classes

```
IGenericService<T>             IGenericDAO<T>
       ↑                              ↑
IClienteService               IClienteDAO
       ↑                              ↑
GenericService<T>  ←─uses─→  GenericDAO<T>
       ↑                              ↑
ClienteService                ClienteDAO
```

A classe `GenericService` é abstrata e delega todas as operações para o DAO via método `getDAO()`, que cada subclasse implementa fornecendo seu próprio DAO.

---

## Como Executar

1. Clone o repositório
2. Abra o projeto em sua IDE de preferência (IntelliJ, Eclipse, etc.)
3. Certifique-se de que o JDK 25 está configurado
4. Adicione o JUnit 4 como dependência (via Maven, Gradle ou manualmente)

**Maven:**
```xml
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
    <scope>test</scope>
</dependency>
```

---

## Testes

O projeto utiliza TDD com JUnit 4. Os testes cobrem as camadas de DAO e Service de forma independente, utilizando um mock manual com estado real para simular persistência.

### `ClienteDAOTest`

| Teste | Descrição |
|---|---|
| `pesquisarCliente` | Verifica que um cliente cadastrado pode ser consultado |
| `salvarCliente` | Verifica que um novo cliente é salvo com sucesso |
| `excluirCliente` | Verifica que um cliente é removido corretamente |
| `alterarCliente` | Verifica que os dados de um cliente são atualizados |

### `ClienteServiceTest`

| Teste | Descrição |
|---|---|
| `pesquisarCliente` | Verifica consulta via camada de serviço |
| `salvarCliente` | Verifica salvamento via camada de serviço |
| `excluirCliente` | Verifica exclusão e ausência do registro após remoção |
| `alterarCliente` | Verifica alteração de dados via camada de serviço |
| `buscarTodos` | Verifica retorno de todos os registros cadastrados |

### Sobre o `ClienteDaoMock`

O mock implementa `IClienteDAO` com um `HashMap` interno, simulando persistência real durante os testes. Isso garante que operações como `excluir` e `consultar` se comportem de forma consistente entre si, tornando os testes realmente confiáveis.

Para executar todos os testes, basta rodar a suite pela IDE ou via linha de comando com seu build tool configurado.
# Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework

Criação de repositório com as implementações dos padrões de projeto explorados no Lab "Explorando Padrões de Projetos na Prática com Java".
Padrões utilizados:
- Singleton
- Strategy/Repository
- Facade

## Campos
### Customer

| Campo    | Tipo     | exemplo     | Origem da Informação |
|:---------|:---------|:------------|----------------------|
| `id`     | `Long`   | 1           | `Aplicação`          |
| `name`   | `String` | João        | `Usuário`            |
| `CPF`    | `String` | 99999999999 | `Usuário`            |
| `Adress` | `Classe` |             | `API Via Cep`        |
| `Bank`   | `Classe` |             | `API BrasilAPI`      |


### Address
- Dados consumidos via API da Via Cep

| Campo         | Tipo       | exemplo     | Origem da Informação |
|:--------------|:-----------|:------------|----------------------|
| `cep`         | `String`   | 01001-000   | `API Via Cep`          |
| `logradouro`  | `String`   | Praça da Sé | `API Via Cep`          |
| `complemento` | `String`   | lado ímpar  | `API Via Cep`          |
| `unidade`     | `String`   |             | `API Via Cep`          |
| `bairro`      | `String`   | Sé          | `API Via Cep`          |
| `localidade`  | `String`   | São Paulo   | `API Via Cep`          |
| `uf`          | `String`   | SP          | `API Via Cep`          |
| `estado`      | `String`   | São Paulo   | `API Via Cep`          |
| `regiao`      | `String`   | Sudeste     | `API Via Cep`          |
| `ibge`        | `String`   | 3550308     | `API Via Cep`          |
| `gia`         | `String`   | 1004        | `API Via Cep`          |
| `ddd`         | `String`   | 11          | `API Via Cep`          |
| `siafi`       | `String`   | 7107        | `API Via Cep`          |

### Bank
- Dados consumidos via API da BrasilAPI

| Campo  | Tipo      | exemplo                       | Origem da Informação |
|:-------|:----------|:------------------------------|----------------------|
| `ispb` | `String`  | 90400888                      | `API BrasilAPI`      |
| `name` | `String`  | BCO SANTANDER (BRASIL) S.A.   | `API BrasilAPI`      |
| `code` | `Integer` | 33                            | `API BrasilAPI`      |
| `code` | `Integer` | BANCO SANTANDER (BRASIL) S.A. | `API BrasilAPI`      |


## Linguagens utilizadas
- Java Versão 21.0.7
- Spring Boot 3.5.5

## Referências
- [DIO - Design Patterns](https://github.com/digitalinnovationone/lab-padroes-projeto-spring)




## Autores

- [@Anderson-G-Silva](https://github.com/Anderson-G-Silva)



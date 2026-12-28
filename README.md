# Lista 7 · Matrizes e Arquivos

Exercícios de matrizes (arrays bidimensionais) e gravação de arquivos de texto em Java.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Lista 7 da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul). Cada pasta é um exercício independente com um `src/Main.java`. No fim, os programas gravam (ou perguntam se querem gravar) os resultados em um `.txt`.

## Exercícios

| Nº | Pasta | O que faz | Arquivo gerado |
|---|---|---|---|
| 1 | `1-Valor/` | Matriz quadrada de ordem ímpar (3 a 11): mostra formatada, soma, média e maior valor | `resultado_matriz.txt` |
| 2 | `2-Mercados/` | Preços de 5 produtos em 5 supermercados: média por produto e soma por supermercado | `precos.txt` |
| 3 | `3-Colegio/` | Nomes e 2 notas de N alunos: médias, maior nota e aluno | `dados_alunos.txt` |
| 4 | `4-Olimpiadas/` | 5 saltos de N atletas: média de cada um, maior e menor média | `dados_olimpiadas.txt` |
| 5 | `5-loteria/` | N cartelas de 6 números (1 a 60, sem repetição) geradas aleatoriamente, sorteio e acertos por cartela | `loteria_dados.txt` |

Os `.txt` que já estão nas pastas (`resultado_matriz.txt`, `precos.txt`, `dados_alunos.txt`) são saídas de execuções anteriores.

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

Rode a partir da pasta do exercício, para o `.txt` ser gravado nela (o caminho é relativo ao diretório atual):

```bash
cd 2-Mercados
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No IntelliJ IDEA: **File > Open** na pasta do exercício, marque `src` como *Sources Root* se preciso e rode `Main`.

## Estrutura

```
<n>-<Exercicio>/
├── src/Main.java
└── <saida>.txt      # gerado ao rodar
```

## Status e próximos passos

Concluído (exercícios de aula). Ideias:

- Ler os dados de volta do `.txt` (hoje só grava)
- Separar os cálculos (soma, médias, acertos) em métodos e testar com JUnit
- Tratar entrada inválida com `try/catch` de `InputMismatchException`

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul

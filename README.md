# Calculadora de Imposto de Renda

Aplicação web desenvolvida em Java para calcular o imposto de renda, verificar a situação de isenção e calcular a restituição.

## Funcionalidades

- Cálculo do imposto de renda
- Verificação de isenção
- Cálculo de restituição
- Interface web para informar renda, dependentes, despesas e imposto anterior

## Compilação e testes

Na pasta do projeto Maven (`impost_renda`), execute:

```powershell
mvn test
mvn package
```

O arquivo WAR gerado estará em:

```text
target/TrabalhoLPB2.war
```

## Executando

1. Acesse a pasta `impost_renda` e compile o projeto com `mvn package`.
2. Implante `target/TrabalhoLPB2.war` em um servidor compatível com Jakarta Servlet 6.
3. Acesse a aplicação pela URL configurada no servidor.

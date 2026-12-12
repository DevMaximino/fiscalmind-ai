# FiscalMind AI

(Em desenvolvimento) Aplicação Java para leitura e exibição dos principais dados de uma NF-e em XML. Projeto com o objetivo de estudar e analisar o ecossistema Java dentro do contexto fiscal. Colaboração de Inteligencia Artificial com o Copilot no VSCode e o ChatGPT.

## Requisitos

- Java 21
- Maven

## Compilar

```powershell
mvn package
```

## Executar

```powershell
java -cp target\classes br.com.fiscalmind.app.Main data\samples\nfe_teste.xml
```

O XML em `data\samples` é um arquivo de exemplo para execução local.

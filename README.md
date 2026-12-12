# FiscalMind AI

Aplicação Java para leitura e exibição dos principais dados de uma NF-e em XML.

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

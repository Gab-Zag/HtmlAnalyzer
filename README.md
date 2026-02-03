# HTML Analyzer - Internship Test

Este projeto resolve o teste técnico de software Development Intern

## Objetivo

A partir de uma URL, o programa analisa o HTML recebido (seguindo as regras do teste) e retorna 

### caso o HTML seja malformado, o programa retorna:
```
malformed HTML
```

### caso não seja possível acessar a URL
```
URL connection error
```

## Como compilar

```
No diretório contendo o arquivo 'HtmlAnalyzer.java`;
```

## Como executar
```
java HtmlAnalyzer<URL>
```

### Exemplo: 
```
java HtmlAnalyzer http://hiring.axreng.com/internship/example1.html
java HtmlAnalyzer http://hiring.axreng.com/internship/example2.html
java HtmlAnalyzer http://hiring.axreng.com/internship/example3.html
java HtmlAnalyzer http://hiring.axreng.com/internship/example4.html
java HtmlAnalyzer http://hiring.axreng.com/internship/example5.html
```

## Regras respeitadas
- Apenas JDK 17
- Nenhuma biblioteca externa
- Nenhuma API de HTML, XML ou DOM
- Estrutura validada com pilha
- Detecção de HTML malformado implementada
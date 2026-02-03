# HtmlAnalyzer

Solução desenvolvida em Java para o teste técnico de **Software Development Intern (Remote) - Axur**.

O programa recebe uma URL como argumento, obtém o conteúdo HTML da página e retorna o trecho de texto localizado no **nível mais profundo da estrutura HTML**, conforme as regras definidas no enunciado do desafio.

---

## Descrição da solução

A aplicação realiza as seguintes etapas:

1. Conecta-se à URL fornecida via linha de comando.
2. Lê o conteúdo HTML como texto bruto.
3. Analisa o HTML linha por linha, utilizando uma **pilha (stack)** para controlar a profundidade das tags.
4. Identifica o trecho de texto que se encontra no maior nível de profundidade.
5. Em caso de empate de profundidade, retorna o **primeiro trecho encontrado**.
6. Detecta estruturas HTML malformadas (tags não balanceadas ou fora de ordem).

---

## Requisitos técnicos

- **Java JDK 17**
- Sistema operacional: Linux, macOS ou Windows
- Não utiliza bibliotecas externas ao JDK
- Não utiliza APIs de parsing HTML, XML ou DOM

---

## Compilação

No diretório que contém o arquivo `HtmlAnalyzer.java`, execute:

```bash
javac HtmlAnalyzer.java

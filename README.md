# 🏙️ Consulta-CEP

## 📘 Sobre

O **Consulta-CEP** é um projeto desenvolvido para realizar consultas de endereços a partir de um **CEP informado pelo usuário**, utilizando consumo de API via HTTP e tratamento de dados em formato **JSON**.
O objetivo é aprimorar o aprendizado sobre **integração de APIs**, **serialização de dados** e **boas práticas de programação**.

---

## 📑 Sumário

1. [Sobre](#-sobre)
2. [Objetivos do projeto](#-objetivos-do-projeto)
3. [Tecnologias utilizadas](#-tecnologias-utilizadas)
4. [Como usar](#-como-usar)
5. [Funcionalidades](#-funcionalidades)
6. [Estrutura do projeto](#-estrutura-do-projeto)
7. [Exemplo de uso](#-exemplo-de-uso)
8. [Contribuindo](#-contribuindo)
10. [Contato](#-contato)

---

## 🎯 Objetivos do projeto

* Consumir uma **API de CEP** e interpretar os dados retornados.
* Converter o **JSON** recebido em objetos de domínio.
* Exibir os dados de endereço de forma clara e organizada.
* Tratar **erros e exceções**, como CEP inválido ou indisponível.

---

## 🧰 Tecnologias utilizadas

* **Linguagem:** Java
* **Requisições HTTP:** `java.net.http.HttpClient`
* **Tratamento de JSON:** GSON / Jackson
* **IDE recomendada:** IntelliJ IDEA / VS Code / Eclipse

---

## 🚀 Como usar

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/CalebeLouGer/consulta-cep.git
   ```

2. **Acesse o diretório:**

   ```bash
   cd consulta-cep
   ```

3. **Compile o projeto:**

   ```bash
   mvn clean package
   ```

4. **Execute a aplicação:**

   ```bash
   java -jar target/consulta-cep-<versão>.jar
   ```

5. **Digite o CEP desejado** (ex: `01001000`) e aguarde o retorno.

---

## ⚙️ Funcionalidades

* 🔍 Consulta de endereço a partir de um CEP.
* 🌐 Consumo de API pública de CEP.
* 📦 Conversão de dados JSON para objeto Java.
* ⚠️ Tratamento de exceções e mensagens de erro.

---

## 🗂️ Estrutura do projeto

```
src/
 └─ main/
     ├─ java/
     │   └─ com/consultacep/
     │       ├─ Application.java          # Classe principal
     │       ├─ model/
     │       │   └─ Endereco.java         # Classe de modelo
     │       └─ service/
     │           └─ ConsultaCepService.java
     └─ resources/
         └─ application.properties
```

---

## 💡 Exemplo de uso

```
Digite o CEP para consulta: 01001000

Resultado:
Logradouro: Praça da Sé  
Bairro: Sé  
Cidade: São Paulo  
Estado: SP  
Complemento: lado ímpar
```

---

## 🤝 Contribuindo

Contribuições são sempre bem-vindas!

1. Faça um **fork** do repositório.
2. Crie uma **branch** para sua modificação:

   ```bash
   git checkout -b feature/nova-funcionalidade
   ```
3. Faça **commit** das suas alterações:

   ```bash
   git commit -m "Adiciona nova funcionalidade"
   ```
4. Envie para o seu fork:

   ```bash
   git push origin feature/nova-funcionalidade
   ```
5. Abra um **Pull Request** detalhando as mudanças.

---

## 📬 Contato

**👤 Calebe Lourenço**
📧 [calebelourenco581@gmail.com](mailto:calebelourenco581@gmail.com)
💼 [LinkedIn](https://www.linkedin.com/in/calebelouger)
💻 [GitHub](https://github.com/CalebeLouGer)

---

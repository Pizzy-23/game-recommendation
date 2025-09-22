# 🚀 API de Recomendação de Jogos

Uma API RESTful inteligente construída com **Java 17** e **Spring Boot 3**, que utiliza a **RAWG Video Games Database API** para fornecer recomendações personalizadas de jogos para PC.

A aplicação foi projetada com base em princípios de **Arquitetura Hexagonal (Ports & Adapters)** e **Domain-Driven Design (DDD)**, garantindo um código limpo, testável e fácil de manter.

---

## ✨ Funcionalidades

- **Recomendação Dinâmica:** Busca e processa dados de jogos em tempo real a partir da API da RAWG.  
- **Entrada Flexível:** O usuário pode obter recomendações fornecendo um nome de jogo, uma lista de gêneros, ou uma combinação de ambos.  
- **Filtragem por Hardware:** Resultados filtrados para exibir apenas os jogos compatíveis com a quantidade de memória RAM informada pelo usuário.  
- **Busca Balanceada:** Combina resultados de duas buscas (gêneros + estilos) para garantir variedade e relevância.  
- **Documentação Automática:** Interface Swagger UI interativa para fácil visualização e teste dos endpoints.  

---

## 🏛️ Arquitetura

Este projeto segue uma arquitetura limpa, separando as responsabilidades em três camadas principais:

- **domain (O Coração):** Contém os modelos de negócio puros (POJOs) e a lógica de negócio central. Sem dependências externas.  
- **application (O Cérebro):** Orquestra os casos de uso. Define interfaces (Portas) para interação externa.  
- **infrastructure (Os Conectores):** Contém REST Controllers, cliente da API RAWG e configuração do Spring.  

---

## 🔧 Pilha de Tecnologia

- **Linguagem:** Java 17  
- **Framework:** Spring Boot 3.x  
- **Gerenciador de Build:** Maven  
- **Banco de Dados:** H2 (configurado, mas não usado para a lógica principal)  
- **Fonte de Dados Externa:** RAWG Video Games Database API  
- **Documentação da API:** SpringDoc OpenAPI (Swagger UI)  
- **Utilitários:** Lombok  

---

## ⚙️ Configuração e Instalação

Antes de rodar a aplicação, configure sua chave da **RAWG API**.

### Pré-requisitos
- JDK 17 ou superior  
- Maven (ou o Maven Wrapper `mvnw`)  

### Passos
1. Obtenha sua chave da RAWG API: [RAWG Docs](https://rawg.io/apidocs).  
2. Edite o arquivo `src/main/resources/application.properties` e configure:  
   ```properties
   rawg.api.key=SUA_CHAVE_DE_API
   ```
3. Rode a aplicação:  
   ```bash
   ./mvnw spring-boot:run
   ```

A API estará disponível em: [http://localhost:8080](http://localhost:8080)

---

## 📖 Uso da API

### Endpoint Principal
- **Método:** `POST`  
- **URL:** `http://localhost:8080/api/recommendations`  

### Corpo da Requisição (JSON)
```json
{
  "userSystem": {
    "memoryInGB": 16
  },
  "games": ["Nome de um Jogo"],
  "styles": ["genero-1", "genero-2"]
}
```

- `userSystem.memoryInGB`: **Obrigatório** — Quantidade de RAM em GB.  
- `games`: (Opcional) Lista de jogos para extrair gêneros.  
- `styles`: (Opcional) Lista de slugs de gêneros (ex: `rts`, `puzzle`, `indie`).  

---

## 🔍 Exemplos de Requisição

### 1. Baseada em um Jogo
```json
{
  "userSystem": {    
    "videoCard": "NVIDIA GTX 1060",
    "processor": "Intel Core i5-7400",
    "memoryInGB": 8,
    "so": "Windows 10"
    },
  "games": ["Total War: Warhammer III"],
  "styles": []
}
```

### 2. Baseada em Estilos
```json
{
  "userSystem": {    
    "videoCard": "NVIDIA GTX 1080",
    "processor": "Intel Core i5-7400",
    "memoryInGB": 8,
    "so": "Windows 10"
    },
  "games": [],
  "styles": ["rts", "turn-based-strategy"]
}
```

### 3. Combinada
```json
{
  "userSystem": {    
    "videoCard": "AMD RX 580",
    "processor": "Intel Core i7-8000",
    "memoryInGB": 8,
    "so": "Windows 10"
    },
  "games": ["Portal 2"],
  "styles": ["indie"]
}
```

---

## 📚 Documentação Interativa

Após iniciar a aplicação, acesse o Swagger UI:  
👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 💡 Próximas Melhorias

- Implementar **cache** (Caffeine ou Redis) para reduzir chamadas repetidas.  
- Adicionar filtro de hardware avançado (**CPU e GPU**).  
- Criar **testes unitários e de integração**.  
- Disponibilizar **Dockerfile** para facilitar o deploy.  

---

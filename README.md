# 💼 Sistema de Folha de Pagamento em Java

## 📌 Sobre o projeto
Este projeto foi desenvolvido com o objetivo de simular um sistema simples de folha de pagamento em Java. A aplicação permite cadastrar funcionários, armazenar seus dados e calcular o salário final de acordo com o tipo de colaborador.

A proposta foi construída com foco na prática dos conceitos fundamentais da linguagem Java, como entrada e saída de dados, estruturas condicionais, estruturas de repetição, uso de listas com `ArrayList`, classes, métodos e cálculos matemáticos.

---

## 🎯 Objetivo
Desenvolver um sistema que permita:

- cadastrar funcionários;
- armazenar suas informações;
- calcular o salário final de acordo com o tipo de colaborador;
- gerar a folha de pagamento com os dados cadastrados.

---

## ⚙️ Funcionalidades
O sistema possui as seguintes opções no menu:

- `1` - Cadastrar Funcionário Padrão
- `2` - Cadastrar Funcionário Comissionado
- `3` - Cadastrar Funcionário Produção
- `4` - Gerar Folha de Pagamento
- `0` - Sair do Programa

---

## 👥 Tipos de funcionários

### 1. Funcionário Padrão
**Dados cadastrados:**
- Nome
- Matrícula

**Cálculo do salário:**
- Salário fixo de **R$ 1.500,00**
- Sem adicionais

---

### 2. Funcionário Comissionado
**Dados cadastrados:**
- Nome
- Matrícula
- Valor total de vendas
- Percentual de comissão

**Cálculo do salário:**
- Salário fixo de **R$ 1.500,00**
- Comissão calculada sobre o valor das vendas

**Exemplo:**
- Vendas: `8000`
- Comissão: `5%`
- Comissão calculada: `400`
- Salário final: `1900`

---

### 3. Funcionário Produção
**Dados cadastrados:**
- Nome
- Matrícula
- Quantidade de peças produzidas
- Valor por peça

**Cálculo do salário:**
- Salário fixo de **R$ 1.500,00**
- Valor adicional com base na produtividade

**Exemplo:**
- Quantidade de peças: `150`
- Valor por peça: `0,20`
- Produtividade: `30,00`
- Salário final: `1530,00`

---

## 🧠 Conceitos aplicados
Durante o desenvolvimento, foram utilizados os seguintes conceitos da linguagem Java:

- Tipos de dados primitivos e compostos
- Variáveis e constantes
- Entrada e saída de dados com `Scanner` e `System.out`
- Estruturas condicionais (`if`, `else if`, `switch`)
- Estruturas de repetição (`do-while`, `for`)
- Estruturas de seleção para menu
- Manipulação de listas com `ArrayList`
- Organização do código em classes e métodos
- Processamento de informações e cálculos matemáticos
- Validação de dados de entrada

---

## 🛠️ Tecnologias utilizadas
- Java
- VS Code
- Git
- GitHub

---

## 🏗️ Estrutura do projeto
O projeto possui duas classes principais:

### `Main`
Responsável por:
- exibir o menu;
- ler os dados digitados pelo usuário;
- cadastrar os funcionários;
- gerar a folha de pagamento;
- controlar a execução do sistema.

### `Funcionario`
Responsável por:
- armazenar os dados de cada funcionário;
- calcular os valores extras;
- calcular o salário final;
- identificar o tipo de funcionário.

---

## ▶️ Como executar o projeto

### 1. Compilar
```bash
javac Main.java
```

### 2. Executar
```bash
java Main
```

---

## 📋 Exemplo de uso
Ao executar o programa, será exibido um menu com opções para cadastro e geração da folha de pagamento.

### Exemplo de fluxo:
1. Cadastrar um funcionário padrão
2. Cadastrar um funcionário comissionado
3. Cadastrar um funcionário produção
4. Gerar a folha de pagamento
5. Encerrar o programa

---

## 💾 Armazenamento dos dados
Os dados dos funcionários são armazenados temporariamente em memória utilizando um `ArrayList`.

Isso significa que:
- os dados ficam disponíveis enquanto o programa está em execução;
- ao encerrar o programa, os dados cadastrados são apagados.

---

## ✅ Regras do sistema
- Todos os funcionários possuem salário fixo de **R$ 1.500,00**
- O programa valida entradas inválidas, como números negativos
- O sistema permite cadastrar quantos funcionários forem necessários
- A folha de pagamento exibe todos os dados e o salário final de cada colaborador

---

## 👨‍💻 Integrantes
- Nome do integrante 1
- Nome do integrante 2
- Nome do integrante 3

---

## 📝 Considerações finais
Este projeto foi importante para praticar a lógica de programação e reforçar os conceitos básicos de Java de forma aplicada. A proposta permitiu desenvolver uma solução simples, funcional e organizada, simulando um cenário real de folha de pagamento.

Além disso, o trabalho contribuiu para o entendimento de como estruturar um sistema com classes, métodos, listas e cálculos, aproximando a teoria da prática no desenvolvimento de software.
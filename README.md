# Felipe, Davi e Gustavo - Sistema de Folha de Pagamento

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
Textos iguais ao objeto interativo: **1–4** e **0 - Sair do Programa**.

- `4` gera linha ”Total de pessoas cadastradas: …” e, para cada um: nome, matrícula, salário fixo e linhas específicas (Extras / vendas / comissão ou produtividade) e salário final.

---

## 👥 Tipos de funcionários (objeto interativo / enunciado)

Dados cadastrados de todos: **Nome** e **Matrícula**.  
Salário fixo (base): **R$ 1.500,00** para todos — constante `SALARIO_BASE` em `Funcionario`.

Menu:  
`1` Padrão · `2` Comissionado · `3` Produção · `4` Folha · `0` Sair do programa.

### 1. Funcionário padrão
- Apenas nome e matrícula. Recebe só o salário base.

---

### 2. Funcionário comissionado
**Entradas (ordem):** nome, matrícula, valor das vendas, comissão percentual.

Comissão: `vendas * percentual / 100`  
Salário final: salário fixo + comissão.

**Exemplo (folha modelo):** vendas `8000`, percentual `5` → comissão `400`, salário final `1900`.

---

### 3. Funcionário de produção
**Entradas (ordem do objeto:** quantidade de peças → valor da peça.

Produtividade (valor exibido na folha): `valorDaPeça × quantidade`.

**Observação:** no PDF de exemplo aparece ”Produtividade: 15.0” para `150` peças e `0,20` por peça; numericamente esperado é `150 × 0,20 = 30`. Este código usa sempre a multiplicação.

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
Todas as classes estão em `Main.java` (entrada da aplicação: `javac Main.java` / `java Main`).

### `Main`
- Menu conforme objeto interativo, `Scanner`, `ArrayList<Funcionario>`
- Cadastros com validação (`do-while`) para valores negativos onde aplicável

### `Funcionario`
- Dados base: nome, matrícula, salário fixo (**R$ 1.500,00**)

### Subclasses
- **`FuncionarioPadrao`**: apenas o salário base
- **`FuncionarioComissionado`**: comissão sobre vendas e salário final
- **`FuncionarioProducao`**: bônus (`valor por peça × quantidade`) e salário final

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
- Constante **R$ 1.500,00** (salário fixo conforme objeto interativo)
- Validação de entradas negativas
- `ArrayList` para todos os funcionários cadastrados
- Opção **0** encerra sem mensagem obrigatória extra

---

## 👨‍💻 Integrantes
- Felipe
- Davi
- Gustavo

---

## 📝 Considerações finais
Este projeto foi importante para praticar a lógica de programação e reforçar os conceitos básicos de Java de forma aplicada. A proposta permitiu desenvolver uma solução simples, funcional e organizada, simulando um cenário real de folha de pagamento.

Além disso, o trabalho contribuiu para o entendimento de como estruturar um sistema com classes, métodos, listas e cálculos, aproximando a teoria da prática no desenvolvimento de software.
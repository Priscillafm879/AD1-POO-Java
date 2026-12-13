# 🏠 Sistema de Monitoramento de Energia Residencial

Projeto acadêmico desenvolvido em **Java**, com aplicação dos conceitos de **Programação Orientada a Objetos (POO)**, para monitorar o consumo de energia elétrica de dispositivos em diferentes cômodos de uma residência.

O sistema permite cadastrar cômodos e aparelhos, controlar o estado dos dispositivos (ligado/desligado), registrar o tempo de uso e calcular o consumo diário de energia e seu respectivo custo.

## 🚀 Funcionalidades

- Cadastro de cômodos da residência.
- Cadastro de dispositivos elétricos por cômodo.
- Controle para ligar e desligar dispositivos.
- Registro do tempo de utilização dos aparelhos.
- Cálculo do consumo diário de energia (kWh).
- Cálculo do custo diário com base na tarifa por kWh.
- Exibição do resumo de consumo da residência.
- Listagem dos dispositivos com maior consumo de energia.

## 🛠️ Tecnologias e conceitos utilizados

- **Java**
- Programação Orientada a Objetos (POO).
- Classes, objetos, atributos e métodos.
- Encapsulamento.
- Vetores (arrays) com capacidade fixa.
- Estruturas de repetição e decisão.
- Validação de dados e tratamento de exceções (`try-catch`).
- Algoritmo de ordenação Bubble Sort.

## 📂 Estrutura do projeto

O sistema foi organizado nas seguintes classes:

| Classe | Responsabilidade |
|---|---|
| `Main` | Inicialização do sistema. |
| `Residencia` | Gerenciamento dos cômodos e cálculo do consumo e custo total. |
| `Comodo` | Cadastro e gerenciamento dos dispositivos de cada cômodo. |
| `Dispositivo` | Controle dos aparelhos e cálculo do consumo individual. |
| `Menu` | Interação com o usuário pelo console. |

## ⚙️ Regras e validações

- Impede o cadastro de cômodos duplicados.
- Impede dispositivos com nomes repetidos no mesmo cômodo.
- Limita a quantidade de cômodos e dispositivos.
- Permite registrar o tempo de uso somente quando o dispositivo está ligado.
- Exige que o tempo de uso seja maior que zero.
- Trata entradas inválidas para evitar erros durante a execução.

## 📊 Ordenação do consumo

O sistema utiliza o algoritmo **Bubble Sort** para ordenar manualmente os dispositivos de acordo com o consumo de energia, apresentando primeiro aqueles que mais consumiram.

## 🎯 Objetivo acadêmico

O projeto teve como objetivo aplicar, na prática, os fundamentos da programação em Java, especialmente Programação Orientada a Objetos, organização em classes, manipulação de vetores, validação de dados e algoritmos de ordenação.

## 🛠️ Tecnologias utilizadas

- Java (OpenJDK 17)
- Git e GitHub
- Visual Studio Code

## ▶️ Como executar o projeto

1. Clone este repositório:

   ```bash
   https://github.com/Priscillafm879/AD1-POO-Java
   ```

2. Abra o projeto em uma IDE de sua preferência, como o VS Code ou IntelliJ IDEA.

3. Compile os arquivos Java.

4. Execute a classe `Main` para iniciar o sistema.




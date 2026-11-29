# ⚡ Sistema de Gestão de Contas de Energia

Projeto desenvolvido em Java com foco na aplicação prática dos pilares e recursos de **Programação Orientada a Objetos (POO)**. O sistema gerencia o histórico móvel dos últimos 12 meses de consumo elétrico de um imóvel, calcula tarifas com aplicação condicional de impostos e gera relatórios consolidados.

---

## 📋 Funcionalidades Implementadas

- **Identificação Automática de Imóveis:** Cada imóvel cadastrado recebe automaticamente um código de registro numérico sequencial.
- **Cadastro de Contas Mensais (`YearMonth`):** Registro de leituras (anterior e atual) vinculadas a um mês e ano de referência no formato `MM/yyyy`.
- **Histórico Deslizante (12 Últimos Meses):** Mantém automaticamente apenas as 12 faturas mais recentes ordenadas cronologicamente, descartando a mais antiga quando um novo mês entra e bloqueando faturas anteriores à janela atual.
- **Cálculo de Consumo e Tarifa:**
    - Tarifa base de **R$ 0,92 por kWh**.
    - **Faixa de isenção:** Consumos inferiores a **90 kWh** pagam apenas o valor base.
    - **Tributação:** Consumos a partir de **90 kWh** recebem acréscimo de **2,5%** de taxa de iluminação pública e **22%** de ICMS (calculado sobre o valor base + iluminação).
- **Validações de Integridade:** Impede datas nulas ou futuras, leituras negativas, leitura atual menor que a anterior e duplicidade de contas para o mesmo mês/ano.
- **Relatórios e Análises:**
    - Relatório geral ordenado dos últimos 12 meses com valores formatados (`R$ 0,00`).
    - Cálculo do valor médio mensal baseado na quantidade real de faturas cadastradas.
    - Filtragem de contas acima da média.
    - Identificação automática da conta mais cara do período.

---

## 🏗️ Estrutura do Projeto

O código está organizado no pacote `poo`:

- **`ContaEnergia.java`**: Representa uma fatura mensal, encapsulando leituras, constantes tributárias, validações de domínio, regras de cálculo de valor, comparação entre faturas e formatação de resumo.
- **`Imovel.java`**: Gerencia a unidade consumidora com seu código de registro automático e a janela cronológica das últimas 12 contas, realizando ordenação, cálculo de média, busca da maior fatura e montagem de relatórios.
- **`App.java`**: Classe principal (`main`) responsável por instanciar o imóvel, simular a inserção de 13 meses (validando a janela deslizante de 12 meses) e exibir os relatórios no console.

---

## 🧠 Recursos de POO Utilizados

1. **Abstração e Modelagem de Domínio**
    - Representação fiel das entidades `Imovel` e `ContaEnergia`, isolando atributos e regras de negócio pertinentes ao problema.

2. **Encapsulamento e Defesa de Estado**
    - Atributos protegidos com modificador `private`.
    - Exposição segura da coleção em `Imovel.getContas()` via `Collections.unmodifiableList()`, impedindo alterações externas sem passar pelas regras de `adicionarConta()`.

3. **Associação e Composição (`1:N`)**
    - Relacionamento entre `Imovel` e `ContaEnergia` utilizando `List<ContaEnergia>` ordenada cronologicamente.

4. **Membros Estáticos (`static` e `static final`)**
    - Uso de atributo de classe (`private static int contador`) em `Imovel` para geração automática de IDs sequenciais entre instâncias.
    - Uso de constantes compartilhadas (`private static final`) em `ContaEnergia` para alíquotas e tarifas.

5. **Sobrescrita de Métodos (`@Override` de `equals` e `hashCode`)**
    - Implementação personalizada em `ContaEnergia` comparando `mesReferencia`, garantindo identificação de duplicidades lógicas na coleção.

6. **Programação Defensiva e Tratamento de Exceções**
    - Uso de `IllegalArgumentException` nos construtores e métodos para blindar o estado dos objetos contra datas futuras, leituras inconsistentes, listas vazias ou faturas duplicadas/fora da janela de 12 meses.

7. **API Moderna de Datas e Expressões Lambda**
    - Uso de `java.time.YearMonth` e `DateTimeFormatter` para manipulação segura de períodos mensais.
    - Uso de `Comparator.comparing()` com *Method Reference* (`ContaEnergia::getMesReferencia`) para manter o histórico ordenado.

8. **Separação de Responsabilidades (SoC)**
    - Métodos de relatório em `Imovel` e `ContaEnergia` retornam `String` formatada (via `StringBuilder` e `String.format`), deixando a saída de console (`IO.println`) isolada na classe `App`.

---
## 📐 Diagrama de Classes (UML)

![Diagrama de Classes](docs/diagrama.png)

## 🚀 Como Executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/VictorAms12/contasDeEnergia.git](https://github.com/VictorAms12/contasDeEnergia.git)
   ```
2. Abra a pasta do projeto no **IntelliJ IDEA** (ou outra IDE Java de sua preferência) com o **JDK 23+** configurado.
3. Localize e execute o método `main` da classe `poo.App`.

---

## 👨‍💻 Autor

Desenvolvido por **Víctor Alexandre** — Análise e Desenvolvimento de Sistemas (IFTO).
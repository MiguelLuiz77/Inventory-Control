# 📦 Controle de Estoque

Um sistema em Java desenvolvido para consolidação de conceitos fundamentais da Orientação a Objetos (OO) e manipulação de coleções dinâmicas. O projeto simula o gerenciamento operacional de um estoque de produtos, controlando o fluxo de entradas, saídas, níveis críticos de armazenamento e relatórios informativos.

## 🚀 Funcionalidades Implementadas

- **Cadastro Restrito**: Permite o registro de novos produtos no sistema apenas se estiverem marcados como disponíveis (`disponivel = true`).
- **Movimentação de Entrada**: Incrementa dinamicamente a quantidade de um produto cadastrado localizando-o pelo nome (ignorando maiúsculas e minúsculas).
- **Movimentação de Saída com Validação**: Reduz a quantidade em estoque com dupla camada de segurança:
  - Valida se o produto realmente existe no inventário.
  - Impede a retirada caso a quantidade solicitada seja superior ao saldo disponível.
- **Monitoramento de Nível Crítico**: Varre o estoque e emite alertas automáticos para produtos com quantidade **abaixo de 10 unidades**.
- **Indicadores de Desempenho**: Exibe em tempo real o total absoluto de itens armazenados e a variedade de tipos de produtos gerenciados.

---

## 🛠️ Estrutura do Projeto

O sistema é composto por três classes principais organizadas de forma coesa:

1. **`Produto.java`**: Representa a entidade básica do sistema contendo os atributos encapsulados (`nome`, `disponivel`, `quantidade`), construtor, métodos para manipulação direta do saldo (`adicionarQuantidade`, `retirarQuantidade`) e métodos seletores/modificadores (*Getters* e *Setters*).
2. **`Estoque.java`**: Centraliza a inteligência de negócio através de uma coleção `ArrayList<Produto>`. Contém os métodos de busca, fluxo de movimentação, listagem e cálculos matemáticos agregados.
3. **`Principal.java`**: Ponto de entrada da aplicação (`main`) que inicializa o estoque com dados fictícios (Ex: *Leite Ninho, Bolacha Oreo, Chocolate 50%, Leite Condensado*) e executa um fluxo completo de testes operacionais.

---

## 💻 Demonstração de Uso (Console)

O fluxo principal do programa realiza as seguintes operações ordenadas:
- Inicializa o estoque e computa os totais iniciais.
- Registra novas entradas de mercadorias.
- Realiza baixas por saídas de estoque (processando sucessos e tratando exceções).
- Dispara a rotina de análise de estoque baixo.
- Imprime a listagem consolidada de produtos.

---

## 🔧 Como Executar o Projeto

### Pré-requisitos
- **Java Development Kit (JDK)** instalado (versão 11 ou superior recomendada).
- IDE de sua preferência (como IntelliJ IDEA, Eclipse ou NetBeans) ou o terminal de comandos.

### Passos para Execução
1. Clone o repositório para sua máquina local:
   ```bash
   git clone [https://github.com/seu-usuario/ControleDeEstoque.git](https://github.com/seu-usuario/ControleDeEstoque.git)
2. ​Abra a pasta do projeto em sua IDE favorita.
3. ​Localize o arquivo Principal.java dentro do diretório src/.
4. ​Execute o arquivo (Run) para visualizar o comportamento do sistema impresso no console.

 ## ​🧠 Conceitos Praticados

- ​Encapsulamento: Uso rigoroso de modificadores de acesso private e métodos acessores para proteção de dados
    sensíveis.

- ​Manipulação de Coleções: Utilização de ArrayList para armazenamento dinâmico de objetos.

- ​Iterações e Condicionais: Laços for-each estruturados combinados com validações robustas (if/else) para varredura e busca de dados.

- ​Métodos com Assinatura e Retorno: Implementação de lógica modularizada com passagem de parâmetros e retornos específicos de tipos primitivos.

---------------------------------------------------------------------------------------------------------------------------------------------------

​Desenvolvido com fins didáticos para aprimoramento de lógica estruturada e POO em Java. ☕

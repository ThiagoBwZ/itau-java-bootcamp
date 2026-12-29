# 🏦 Bootcamp Itaú - Java com Inteligência Artificial

Repositório destinado ao acompanhamento prático, documentação de estudos e desafios de código do Bootcamp oficial do **Itaú Unibanco** em parceria com a **DIO**.

---

## 🧠 Módulo 1: Fundamentos da IA Moderna
- **PLN (Processamento de Linguagem Natural):** Modelos probabilísticos focados em calcular a probabilidade estatística da próxima palavra/token.
- **LLMs vs SLMs:** Modelos massivos de bilhões de parâmetros versus modelos compactos otimizados para tarefas específicas ou execução local (*open-source*).
- **Parâmetros e Tokens:** Os parâmetros definem a capacidade analítica e o refinamento do modelo; os tokens representam o vocabulário fundamental de entrada e saída.
- **Deep Learning & Inferência:** Redes neurais multicamadas que realizam conclusões lógicas a partir de premissas e correlações nos dados de treino.

---

## 🤖 Módulo 2: Chatbots, Copilotos e Agentes de IA
- **Chatbots:** Modelos conversacionais que processam e respondem baseados exclusivamente no prompt e no contexto fornecido na janela de interação.
- **Copilotos:** Assistentes contextuais integrados ao fluxo de trabalho (IDE, documentos, e-mails), enriquecendo as respostas com os dados e ferramentas do usuário.
- **Agentes Autônomos:** Sistemas de IA com capacidade de decisão e execução no mundo real através do uso de ferramentas (*tools*), manipulando arquivos, executando comandos de terminal e automatizando fluxos de ponta a ponta.

---

## 🎯 Módulo 3: Introdução à Engenharia de Prompts
- **Janela de Contexto & Memória:** Modelos não possuem memória viva persistente entre requisições; a continuidade da conversa depende do reenvio do histórico dentro dos limites da janela de contexto (*context window*).
- **Estruturação de Prompts Eficazes:** Qualidade das respostas diretamente atrelada à especificidade, delimitação de papéis (*personas/system prompts*), clareza de restrições e definição do formato de saída esperado.
- **Técnicas de Refinamento:** Abordagens de contextualização prática e estruturação de exemplos diretos para redução de ambiguidade e alucinações.
- **Boas Práticas e Segurança:** Cuidados operacionais no dia a dia, proteção contra vazamento de dados sensíveis e mitigação de vulnerabilidades como *prompt injection*.

---

## ⚙️ Módulo 4: Arquitetura de Agentes, Harness e Visão Corporativa Itaú
- **Conceito de Harness:** Ambiente de runtime (ex: Google Antigravity) que conecta o modelo de linguagem (LLM) aos recursos do sistema operacional, habilitando leitura de arquivos, execução de terminal, automação e controle de versão (Git).
- **Skills e Agentes Especializados:** Instruções e ferramentas modulares para suporte analítico, explicação conceitual e resolução orientada de desafios técnicos sem terceirização do aprendizado.
- **Engenharia de Software no Setor Bancário:** Papel do Java como espinha dorsal de sistemas transacionais críticos e de alta escala; modernização de infraestrutura com AWS Cloud; primazia de fundamentos de lógica, segurança e observabilidade sobre frameworks temporários.
- **Cultura de Engenharia & Protagonismo:** Alinhamento a metodologias ágeis em squads multidisciplinares e resolução de problemas reais de negócio.

---

## ☕ Módulo 5: Introdução ao Java e seu Ambiente de Desenvolvimento
- **Arquitetura da Plataforma Java:** Distinção prática entre **JDK** (kit de desenvolvimento com compilador `javac`), **JRE** (ambiente de execução) e **JVM** (máquina virtual responsável pela portabilidade *Write Once, Run Anywhere* via bytecode).
- **Gestão de Versões no Linux:** Configuração do ambiente local no Zorin OS utilizando **OpenJDK 21 LTS** e **SDKMAN!** para alternância limpa entre versões de JDK e ferramentas do ecossistema.
- **Gerenciadores de Build:** Papel do **Apache Maven** (`pom.xml`, ciclo de build e gerenciamento automático de dependências) e visão geral do **Gradle**.
- **IDEs e Fluxo de Execução:** Comparação entre VS Code, IntelliJ IDEA e Eclipse, estrutura de entrada `public static void main(String[] args)` e compilação/execução do primeiro programa Java.

---

## 🧩 Módulo 6: Fundamentos da Sintaxe da Linguagem Java
- **Padrões de Desenvolvimento & Keywords:** Convenções de nomenclatura (`PascalCase` para classes, `camelCase` para variáveis/métodos, `UPPER_SNAKE_CASE` para constantes), palavras reservadas da linguagem e inferência de tipo local com `var`.
- **Tipos Primitivos vs. Referência:** Domínio dos 8 tipos primitivos (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`) e diferença em relação a tipos de referência como `String`, além de entrada de dados via `Scanner` e datas com `OffsetDateTime`.
- **Operadores de Atribuição, Lógicos e Aritméticos:** Avaliações booleanas (`==`, `!=`, `&&`, `||`, `!`) com curto-circuito, operações matemáticas (`+`, `-`, `*`, `/`, `%`), precedência, incremento/decremento (`++`/`--`) e formatação de saída (`System.out.printf`).
- **Operadores Bitwise (Bit-a-Bit):** Visão conceitual de representação binária e manipulação em nível de bit (`&`, `|`, `^`, `~`, `<<`, `>>`, `>>>`).
- **Exercícios Práticos:** Cálculo de idade a partir do ano atual (`OffsetDateTime.now().getYear()`), cálculo de área de quadrado e retângulo e diferença de idade entre duas pessoas.

---

## 🔀 Módulo 7: Estruturas de Controle & Desafios no Setor Bancário
- **Estruturas Condicionais:** Fluxo de decisão com `if / else if / else`, operador ternário (`condicao ? a : b`) e `switch / case` (incluindo *switch expressions* com `->` do Java moderno).
- **Estruturas de Repetição:** Iteração controlada com `for`, `while` e `do-while`.
- **Desafios de Código Entregues ([desafios/01-fundamentos-bancarios/](desafios/01-fundamentos-bancarios/)):**
  1. `ValidacaoOperacaoBancaria.java`: leitura via `Scanner`, comparação exata (*case-sensitive*) de strings com `.equals()` para validar `DEPOSITO`, `SAQUE` e `TRANSFERENCIA` evitando `NullPointerException`.
  2. `ValidacaoCodigoBancario.java`: validação exata de código de agência bancária informado pelo operador vs. código esperado pelo sistema com saída condicional (`ACESSO LIBERADO` / `ACESSO NEGADO`).

---

## 🧱 Módulo 8: POO — Abstração, Classes, Encapsulamento e Records
- **Abstração, Classes e Objetos:** Separação entre molde (`class`) e instância (`new`), modelando apenas atributos e comportamentos essenciais ao domínio do problema.
- **Encapsulamento e Proteção de Estado:** Uso de `private` para proteger atributos, controle de acesso por construtores e métodos com validação de regras de negócio, uso de `this` e membros `static` pertencentes à classe.
- **Java Moderno com `record`:** Definição concisa de classes de dados imutáveis (amplamente usadas como DTOs em APIs Spring Boot), com geração automática de construtor, acessores sem prefixo `get`, `equals()`, `hashCode()`, `toString()` e construtores compactos para validação.

---

## 🧬 Módulo 9: Herança e Polimorfismo em Java
- **Herança Simples (`extends`) & Construtores (`super`):** Reaproveitamento de estado e comportamento com herança única de classes; obrigatoriedade de invocar `super(...)` na primeira linha da subclasse quando a superclasse exige parâmetros no construtor.
- **Modificadores de Visibilidade:** Diferença prática entre `private` (restrito à própria classe), `protected` (visível às subclasses e pacote) e `public`.
- **Polimorfismo (`@Override` vs. Sobrecarga):** Sobrescrita de métodos para especializar comportamento em tempo de execução (ex.: `Conta c = new ContaCorrente(); c.sacar(100);`) versus sobrecarga (*overload*) com assinaturas distintas na mesma classe.
- **Classes `abstract`, `final`, `sealed` e `instanceof`:** Controle rigoroso de hierarquias com `abstract` (não instanciável diretamente), `sealed ... permits ...` do Java moderno e *pattern matching* com `instanceof`.

---

## ⚡ Módulo 10: Dominando Interfaces e Lambda em Java
- **Contratos com `interface` e `implements`:** Desacoplamento de implementações (uma classe herda de apenas 1 classe via `extends`, mas pode implementar múltiplas interfaces via `implements A, B`), com atributos implicitamente `public static final`.
- **Keywords em Interfaces Modernas:** Uso de métodos `default` (comportamento padrão sem quebrar implementações existentes), `static` (utilitários na própria interface) e `private` (reuso interno).
- **Interfaces Funcionais (`@FunctionalInterface`) & Lambdas (`->`):** Regra estrutural de exatamente **1 método abstrato** (permitindo métodos `default`/`static` extras) e uso das 4 interfaces funcionais essenciais de `java.util.function`: `Predicate<T>` (`boolean`), `Consumer<T>` (`void`), `Function<T, R>` (transformação) e `Supplier<T>` (fornecimento).

---
*Status: Em andamento (Previsão de conclusão: Janeiro/2027)*

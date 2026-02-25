# 🚀 Java System Monitor Pro

Um monitor de sistema em tempo real de alta performance desenvolvido em Java. O projeto evoluiu de uma aplicação simples de terminal para uma interface gráfica sofisticada utilizando **JavaFX** e a biblioteca **Medusa** para medidores (Gauges) de alta fidelidade.
<br /><br />

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/javafx-%23FF0000.svg?style=for-the-badge&logo=javafx&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)
![Maven](https://img.shields.io/badge/apachemaven-C71A36.svg?style=for-the-badge&logo=apachemaven&logoColor=white)
![CSS3](https://img.shields.io/badge/css3-%231572B6.svg?style=for-the-badge&logo=css3&logoColor=white)

## 🛠️ Tecnologias Utilizadas

* **Java 21**: Versão moderna da linguagem aproveitando recursos como *Records*.
* **JavaFX**: Framework para criação da interface rica e responsiva.
* **Maven**: Gestão de dependências e ciclo de vida do projeto.
* **Medusa (Hansolo)**: Componentes visuais avançados (Gauges) criados por Java Champions.
* **CSS3**: Estilização personalizada com foco em *Dark Mode* e *Glassmorphism*.

## ✨ Funcionalidades

* **Monitoramento de CPU**: Exibição instantânea via Gauge animado e histórico detalhado através de um `AreaChart` neon.
* **Gestão de Memória**: Acompanhamento de RAM em tempo real (Total, Usada e Livre) com barra de progresso dinâmica.
* **Análise de Processos**: Contador de processos ativos no Sistema Operacional e threads dentro da JVM.
* **Top Process (Vilão)**: Identificação automática e em tempo real do processo que mais consome recursos da CPU.
* **Interface Responsiva**: Layout estruturado em `GridPane` que se ajusta ao conteúdo.

## 🏗️ Arquitetura do Projeto (MVC)

O projeto está organizado seguindo as melhores práticas de separação de responsabilidades:

* **Model**: `SystemMetrics.java` - Estrutura de dados imutável.
* **View**: `dashboard.fxml` e `main.css` - Definição visual e estilo.
* **Controller**: `DashboardController.java` - Ponte entre a lógica e a interface.
* **Service**: `HardwareService.java` e `ProcessService.java` - Comunicação direta com o Sistema Operacional.

## 🚀 Como Executar

### Pré-requisitos
* JDK 17 ou superior instalado.
* Maven configurado no PATH do sistema.

### Comandos Principais

1. **Compilar e rodar o projeto:**
   ```bash
   mvn clean javafx:run
   ```

2. **Gerar o pacote executável (JAR):**
    ```bash
   mvn clean package
   ```

## 🎨 Personalização Visual

O visual do projeto foi customizado via CSS para oferecer uma experiência de usuário (UX) superior, fugindo do aspecto padrão e adotando uma estética *Modern Dark*:

* **Efeito de Brilho (Glow):** As linhas do gráfico possuem um efeito neon (`dropshadow`) para facilitar a leitura em ambientes escuros e destacar picos de processamento.
* **Gradientes:** Uso de preenchimentos degradê (`linear-gradient`) no gráfico de área para evitar poluição visual, mantendo a transparência para que as linhas de grade permaneçam visíveis.
* **Sombras:** Aplicação de `dropshadow` nos cartões para criar profundidade e hierarquia visual, destacando as métricas principais do plano de fundo.



## 🧠 Dificuldades Técnicas Superadas

Durante o desenvolvimento, foram enfrentados e resolvidos desafios críticos de arquitetura e sistemas operacionais:

1.  **Gerenciamento de Threads:** Sincronização rigorosa entre a thread de agendamento (`ScheduledExecutorService`) e a thread da interface gráfica (`JavaFX Application Thread`). O uso de `Platform.runLater()` foi essencial para garantir que a interface permaneça responsiva sem causar travamentos ou *exceptions* de acesso concorrente.



2.  **Cálculos de S.O.:** Tratamento de comportamentos específicos de baixo nível, como valores `NaN` ou `-1.0` retornados na primeira chamada dos sensores de CPU. Implementação de lógica de proteção com `Math.max(0, value)` para garantir a integridade visual dos dados durante a calibração do sistema.

3.  **Modularidade do Java:** Superação das complexidades do sistema de módulos (Project Jigsaw) e configuração do Maven para integrar o **JavaFX** e a biblioteca **Medusa** como dependências externas em versões superiores ao JDK 11.

---

## 👨‍💻 Desenvolvedor

**Alex Fernando** Estudante de Ciência da Computação focado em desenvolvimento Java. Este projeto foi concebido como uma ferramenta didática para explorar a integração entre monitoramento de hardware de baixo nível e interfaces gráficas modernas.

---

## 📚 Contexto Acadêmico

Este projeto foi desenvolvido com o intuito de aplicar na prática conceitos fundamentais de computação, tais como:
* **JMX (Java Management Extensions)**: Monitoramento e gerenciamento de recursos da JVM e do S.O.
* **Sistemas Operacionais**: Estudo de escalonamento de processos, gerenciamento de memória física e threads.
* **Programação Reativa/Event-Driven**: Atualização
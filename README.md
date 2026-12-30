# Sistema de Agendamento de Viagens à Praia

Este projeto é uma aplicação em console desenvolvida em Java com o objetivo de gerenciar pacotes de viagens para a praia, controlar a lotação de vagas em tempo real e calcular o valor total das reservas aplicando regras de negócio e descontos automáticos.

## Conceitos Praticados

Neste projeto foram aplicados os seguintes fundamentos de Programação Orientada a Objetos (POO):

- **Encapsulamento:** Uso de modificadores `private` nos atributos da classe `ViagemPraia` para proteger a integridade das vagas e valores contra alterações indevidas externas.
- **Construtores:** Inicialização segura e consistente do estado do objeto, garantindo que toda nova viagem comece com `vagasOcupadas = 0`.
- **Métodos de Instância:** Separação clara entre comportamentos que alteram o estado do objeto (`void`, como `reservarVagas`) e métodos de consulta ou cálculo que devolvem valores (`return`, como `consultarVagasDisponiveis`, `calcularValorTotal` e `exibirResumo`).
- **Organização em Pacotes:** Divisão estruturada do código entre a camada de modelo (`br.com.viagenspraia.model`) e a camada de execução (`br.com.viagenspraia.app`).

## Funcionalidades e Regras

O sistema garante as seguintes regras de negócio:

- **Validação e bloqueio de reservas:** O método `reservarVagas` impede automaticamente reservas com quantidade menor ou igual a zero ou acima da capacidade disponível no momento.
- **Cálculo dinâmico de lotação:** As vagas livres são sempre calculadas em tempo real pela diferença entre a capacidade total e as vagas já ocupadas (`capacidadePessoas - vagasOcupadas`).
- **Desconto progressivo:** Aplicação automática de **10% de desconto** no método `calcularValorTotal` para reservas de grupos com **5 ou mais pessoas**.
- **Resumo formatado:** Exibição limpa e organizada das informações principais da viagem (destino, estado, data, valor por pessoa e vagas livres).

## Tecnologias

- **Java 21** (Eclipse Adoptium JDK)
- **IntelliJ IDEA**

## Como Rodar

Siga as etapas abaixo no seu terminal para compilar:

1. **Clone o repositório:**
```bash
git clone https://github.com/Raffs3/sistema-viagens-praia.git
cd sistema-viagens-praia
```

2. **Compile os arquivos Java:**
```bash
javac -d out src/br/com/viagenspraia/model/ViagemPraia.java src/br/com/viagenspraia/app/Main.java
```

3. **Execute a classe principal (`Main`):**
```bash
java -cp out br.com.viagenspraia.app.Main
```

> **Dica:** Se estiver usando o IntelliJ IDEA, basta abrir o projeto e clicar no botão **Run** na classe `br.com.viagenspraia.app.Main`.

## Roadmap / Melhorias Futuras

Planejo evoluir este projeto adicionando as seguintes funcionalidades:

- [ ] Menu interativo no console utilizando a classe `Scanner`.
- [ ] Gerenciamento de múltiplas viagens cadastradas utilizando `ArrayList`.
- [ ] Opção de cancelamento de reserva com devolução automática das vagas.
- [ ] Tratamento de exceções para entradas inválidas do usuário.

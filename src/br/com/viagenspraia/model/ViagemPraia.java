package br.com.viagenspraia.model;

public class ViagemPraia {
    private String nomePraia;
    private String estado;
    private String dataViagem;
    private double valorPessoa;
    private int capacidadePessoas;
    private int vagasOcupadas;


    public ViagemPraia(String nomePraia, String estado,
                       String dataViagem, double valorPessoa,
                       int capacidadePessoas) {
        this.nomePraia = nomePraia;
        this.estado = estado;
        this.dataViagem = dataViagem;
        this.valorPessoa = valorPessoa;
        this.capacidadePessoas = capacidadePessoas;
        this.vagasOcupadas = 0;
    }

    public int consultarVagasDisponiveis() {
        return capacidadePessoas - vagasOcupadas;
    }

    public void reservarVagas(int quantidadeVagas) {
        if (quantidadeVagas > 0 && quantidadeVagas <= consultarVagasDisponiveis()) {
           this.vagasOcupadas += quantidadeVagas;
            System.out.println("Viagem solicitada!");
        }
        else {
            System.out.println("Vagas não disponíveis no momento!");
        }
    }
    public double calcularValorTotal(int quantidadePessoas) {
        double valorTotal = this.valorPessoa * quantidadePessoas;
        if (quantidadePessoas >= 5) {
            valorTotal *= 0.90;
        }
        return valorTotal;
    }

    public String exibirResumo() {
        return String.format("Praia: %s (%s) | Data: %s | Valor: R$ %.2f | Vagas livres: %d",
                this.nomePraia, this.estado, this.dataViagem, this.valorPessoa, consultarVagasDisponiveis());
    }
}

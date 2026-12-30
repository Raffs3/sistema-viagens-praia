package br.com.viagenspraia.app;

import br.com.viagenspraia.model.ViagemPraia;

public class Main {
    public static void main(String[] args) {
        ViagemPraia viagemUbatuba = new ViagemPraia("Ubatuba", "SP", "15/12/2026", 100.00, 20);
        ViagemPraia viagemArraialCabo = new ViagemPraia("Arraial do Cabo", "RJ", "17/12/2026", 180.00, 29);

        viagemUbatuba.reservarVagas(6);
        viagemUbatuba.reservarVagas(5);

        System.out.println(viagemUbatuba.exibirResumo());
        double totalUbatuba = viagemUbatuba.calcularValorTotal(6);
        System.out.printf("Valor total da reserva: R$ %.2f\n", totalUbatuba);
    }
}

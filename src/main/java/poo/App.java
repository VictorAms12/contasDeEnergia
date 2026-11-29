package poo;

import java.time.YearMonth;

public class App {
    public static void main(String[] args) {
        Imovel imovel1 = new Imovel(2026);
        ContaEnergia conta1 = new ContaEnergia(250,200, YearMonth.of(2025, 11));
        ContaEnergia conta2 = new ContaEnergia(260,190,YearMonth.of(2025, 12));
        ContaEnergia conta3 = new ContaEnergia(270,210, YearMonth.of(2026, 1));
        ContaEnergia conta4 = new ContaEnergia(250,180,YearMonth.of(2026, 2));
        ContaEnergia conta5 = new ContaEnergia(250,170,YearMonth.of(2026, 3));
        ContaEnergia conta6 = new ContaEnergia(280,230,YearMonth.of(2026, 4));
        ContaEnergia conta7 = new ContaEnergia(280,220,YearMonth.of(2026, 5));
        ContaEnergia conta8 = new ContaEnergia(280,225,YearMonth.of(2026, 6));
        ContaEnergia conta9 = new ContaEnergia(270,210,YearMonth.of(2026, 7));
        ContaEnergia conta10 = new ContaEnergia(250,170,YearMonth.of(2026, 8));
        ContaEnergia conta11 = new ContaEnergia(230,180,YearMonth.of(2026, 9));
        ContaEnergia conta12 = new ContaEnergia(300,230,YearMonth.of(2026, 10));
        ContaEnergia conta13 = new ContaEnergia(300,230,YearMonth.of(2026, 11));
        ContaEnergia conta14 = new ContaEnergia(300,230,YearMonth.of(2025, 1));

        imovel1.adicionarConta(conta1);
        imovel1.adicionarConta(conta2);
        imovel1.adicionarConta(conta3);
        imovel1.adicionarConta(conta4);
        imovel1.adicionarConta(conta5);
        imovel1.adicionarConta(conta6);
        imovel1.adicionarConta(conta7);
        imovel1.adicionarConta(conta8);
        imovel1.adicionarConta(conta9);
        imovel1.adicionarConta(conta10);
        imovel1.adicionarConta(conta11);
        imovel1.adicionarConta(conta12);
        imovel1.adicionarConta(conta13);

        //RELATORIO GERAL
        IO.println(imovel1.gerarRelatorio());
        //VALOR MEDIO
        IO.println(imovel1.calcularMedia());
        //RESUMO ACIMA DE MEDIA
        IO.println(imovel1.gerarResumoAcimaMedia());
        //CONTA MAIS CARA
        IO.println(imovel1.calculaMaisCara());
        IO.println("\n--- TESTANDO VALIDAÇÕES E EXCEÇÕES ---");

        // 1. Tentando adicionar a conta14 (01/2025 - fora da janela dos últimos 12 meses)
        try {
            imovel1.adicionarConta(conta14);
        } catch (IllegalArgumentException e) {
            IO.println("Bloqueio 1 (Conta antiga): " + e.getMessage());
        }

        // 2. Tentando adicionar uma conta com mês duplicado (11/2026 já existe)
        try {
            ContaEnergia contaDuplicada = new ContaEnergia(320, 300, YearMonth.of(2026, 11));
            imovel1.adicionarConta(contaDuplicada);
        } catch (IllegalArgumentException e) {
            IO.println("Bloqueio 2 (Mês duplicado): " + e.getMessage());
        }

        // 3. Tentando criar conta com leitura atual menor que a anterior
        try {
            ContaEnergia contaLeituraInvalida = new ContaEnergia(150, 200, YearMonth.of(2026, 11));
        } catch (IllegalArgumentException e) {
            IO.println("Bloqueio 3 (Leitura inválida): " + e.getMessage());
        }

        // 4. Tentando criar conta com data futura
        try {
            ContaEnergia contaFutura = new ContaEnergia(300, 250, YearMonth.of(2027, 5));
        } catch (IllegalArgumentException e) {
            IO.println("Bloqueio 4 (Data futura): " + e.getMessage());
        }

        //Teste de faixa tributaria
        IO.println("\n======================================");
        Imovel imovel2 = new Imovel(2026);
        IO.println("ID gerado para o Imóvel 1: " + imovel1.getId());
        IO.println("ID gerado para o Imóvel 2: " + imovel2.getId());

        // Conta com consumo >= 90 kWh (120 kWh) para acionar ICMS e iluminação pública
        ContaEnergia contaImovel2A = new ContaEnergia(520, 400, YearMonth.of(2026, 10));
        // Conta com consumo < 90 kWh (60 kWh) na faixa de isenção
        ContaEnergia contaImovel2B = new ContaEnergia(580, 520, YearMonth.of(2026, 11));

        imovel2.adicionarConta(contaImovel2A);
        imovel2.adicionarConta(contaImovel2B);

        IO.println(imovel2.gerarRelatorio());
        IO.println(imovel2.calcularMedia());
        IO.println(imovel2.calculaMaisCara());





    }
}

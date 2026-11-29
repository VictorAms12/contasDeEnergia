package poo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.time.YearMonth;

public class Imovel {
    private int id;
    private static int contador = 1;
    private final List<ContaEnergia> listaConta = new ArrayList<>(12);

    public Imovel(int ano) {
        this.id = contador;
        contador++;
    }

    public boolean adicionarConta(ContaEnergia novaConta) {
        listaConta.sort(Comparator.comparing(ContaEnergia::getMesReferencia));
        if (novaConta == null) {
            return false;
        }
        if(listaConta.contains(novaConta)){
            throw new IllegalArgumentException("A conta ja existe na lista");
        }
        if (listaConta.size() == 12) {
            if (novaConta.getMesReferencia().isBefore(listaConta.get(0).getMesReferencia())) {
                throw new IllegalArgumentException("A conta é muito antiga(+ 12 meses)");
            } else {
                listaConta.remove(0);
                return listaConta.add(novaConta);
            }
        }
        listaConta.sort(Comparator.comparing(ContaEnergia::getMesReferencia));
        return listaConta.add(novaConta);
    }
        public List<ContaEnergia> getContas() {
            return Collections.unmodifiableList(listaConta);
        }
        public String calcularMedia() {
            float soma = 0;
            if (listaConta.isEmpty()) {
                throw new IllegalArgumentException("A lista está vazia.");

            } else {
                for (ContaEnergia c : listaConta) {
                    float valorConta = c.calcularValorTotal();
                    soma += valorConta;
                }
                float media = soma / listaConta.size();
                String valor = String.format("%.2f",media );
                return "VALOR MÉDIO: R$"+valor;
            }
        }

        public String gerarRelatorio() {
        StringBuilder s = new StringBuilder();
            if (listaConta.isEmpty()) {
                throw new IllegalArgumentException("A lista está vazia.");

            } else {
                s.append("RELATÓRIO ANUAL:\n");
                for (ContaEnergia c : listaConta) {
                    s.append(c.gerarResumo());
                }
            }
            return s.toString();
        }
    public String gerarResumoAcimaMedia(){
        StringBuilder s1 = new StringBuilder();
        float soma = 0;
        if (listaConta.isEmpty()) {
            throw new IllegalArgumentException("A lista está vazia.");

        }
        else {
            s1.append("--------------------------------------\nRELATÓRIO DE CONTAS ACIMA DA MÉDIA:\n--------------------------------------\n");
            for (ContaEnergia c : listaConta) {
                soma += c.calcularValorTotal();
            }
            float media = soma / listaConta.size();
            for (ContaEnergia c : listaConta) {
                if (c.calcularValorTotal() > media)
                    s1.append(c.gerarResumo());
            }
            return s1.toString();
        }

        }
        public String calculaMaisCara(){
            StringBuilder s2 = new StringBuilder();
            if (listaConta.isEmpty()) {
                throw new IllegalArgumentException("A lista está vazia.");

            }
            else {
                ContaEnergia maisCara = listaConta.getFirst();
                s2.append("-----CONTA MAIS CARA-----\n");
                for (int i = 1; i < listaConta.size(); i++) {

                    if (listaConta.get(i).isMaisCaraQue(maisCara)) {
                        maisCara = listaConta.get(i);
                    }

                }
                s2.append(maisCara.gerarResumo());
            }

            return s2.toString();

        }

    public int getId() {
        return id;
    }
}





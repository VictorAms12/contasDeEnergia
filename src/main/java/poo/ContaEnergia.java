package poo;


import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class ContaEnergia {
    private YearMonth mesReferencia;
    private float leituraAnterior;
    private float leituraAtual;
    private static final float ICMS = 0.22f;
    private static final float tarifaKWH =0.92f;
    private static final float iluminacao = 0.025f ;

    public ContaEnergia(float leituraAtual, float leituraAnterior, YearMonth mesReferencia) {
        if (mesReferencia == null) {
            throw new IllegalArgumentException("O mês não pode ser nulo.");
        }
        if(mesReferencia.isAfter(YearMonth.now())){
            throw new IllegalArgumentException("A data não pode ser futura");
        }
        if(leituraAnterior < 0 || leituraAtual < 0){
            throw new IllegalArgumentException("As leituras não podem ser negativas.");
        }
        if(leituraAtual < leituraAnterior){
            throw new IllegalArgumentException("A leitura atual não pode ser menor que a anterior.");
        }
        this.leituraAtual = leituraAtual;
        this.leituraAnterior = leituraAnterior;
        this.mesReferencia = mesReferencia;
    }
    public float calcularConsumo(){
        return leituraAtual - leituraAnterior;
    }
    public float calcularValorTotal(){
        float consumo = this.calcularConsumo();
        float valorBase = consumo * tarifaKWH;
        if (consumo < 90){
           return valorBase;
        }
        else {
            float valorIluminacao = valorBase * iluminacao;
            float valorICMS = (valorBase + valorIluminacao) * ICMS;
            return valorICMS + valorIluminacao + valorBase;
        }
    }
    public boolean isMaisCaraQue(ContaEnergia conta){
        return this.calcularValorTotal() > conta.calcularValorTotal();
    }
    public String gerarResumo(){

        float valor = this.calcularValorTotal();
        String valorFormatado = String.format("%.2f",valor);
        return "-------------------\nAno/Mês:"+this.mesReferencia.format( DateTimeFormatter.ofPattern("MM/yyyy"))+"\nConsumo:"+this.calcularConsumo()+"KWH\nValor:R$"+valorFormatado+"\n-------------------";
    }

    public YearMonth getMesReferencia() {
        return mesReferencia;
    }

    public float getLeituraAtual() {
        return leituraAtual;
    }

    public float getLeituraAnterior() {
        return leituraAnterior;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContaEnergia that = (ContaEnergia) o;
        return mesReferencia.equals(that.mesReferencia) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mesReferencia);
    }
}

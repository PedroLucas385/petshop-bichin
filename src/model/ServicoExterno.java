package model;

// Representa um serviço externo terceirizado com custo adicional
public class ServicoExterno extends Servico {
    private double valorTerceirizado;

    public ServicoExterno() {}

    public ServicoExterno(int id, String descricao, double valor, double valorTerceirizado) {
        super(id, descricao, valor);
        this.valorTerceirizado = valorTerceirizado;
    }

    public double getValorTerceirizado() {
        return valorTerceirizado;
    }

    public void setValorTerceirizado(double valorTerceirizado) {
        this.valorTerceirizado = valorTerceirizado;
    }

    // Retorna uma representação textual formatada do serviço externo
    @Override
    public String toString() {
        return "Valor Terceirizado: " + valorTerceirizado +
                "\n" + super.toString();
    }

    // Retorna o valor final somando o valor-base ao valor terceirizado
    @Override
    public double valorFinalDoServico() {
        return getValor() + getValorTerceirizado();
    }
}

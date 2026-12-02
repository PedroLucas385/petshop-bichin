package model;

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

    @Override
    public String toString() {
        return "Valor Terceirizado: " + valorTerceirizado +
                "\n" + super.toString();
    }

    @Override
    public double valorFinalDoServico() {
        return getValor() + getValorTerceirizado();
    }
}

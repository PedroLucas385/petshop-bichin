package model;

// Representa um serviço interno do petshop com responsável técnico (CRMV)
public class ServicoInterno extends Servico {
    private String cmrv;

    public ServicoInterno() {}

    public ServicoInterno(int id, String descricao, double valor, String cmrv) {
        super(id, descricao, valor);
        this.cmrv = cmrv;
    }

    // Retorna o valor final do serviço interno equivalente ao valor-base
    @Override
    public double valorFinalDoServico() {
        return getValor();
    }

    public String getCmrv() {
        return cmrv;
    }

    public void setCmrv(String cmrv) {
        this.cmrv = cmrv;
    }

    // Retorna uma representação textual formatada do serviço interno
    @Override
    public String toString() {
        return  "CMRV:'" + cmrv +
                "\n" + super.toString();
    }
}

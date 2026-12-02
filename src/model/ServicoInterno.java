package model;

public class ServicoInterno extends Servico {
    private String cmrv;

    public ServicoInterno() {}

    public ServicoInterno(int id, String descricao, double valor, String cmrv) {
        super(id, descricao, valor);
        this.cmrv = cmrv;
    }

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

    @Override
    public String toString() {
        return  "CMRV:'" + cmrv +
                "\n" + super.toString();
    }
}

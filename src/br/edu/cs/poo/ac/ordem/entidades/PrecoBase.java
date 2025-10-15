package br.edu.cs.poo.ac.ordem.entidades;

public enum PrecoBase {
    MANUTENCAO_NORMAL(TipoOrdem.MANUTENCAO, Dificuldade.NORMAL, 50.00),
    MANUTENCAO_DIFICIL(TipoOrdem.MANUTENCAO, Dificuldade.DIFICIL, 70.00),
    CONFIGURACAO_NORMAL(TipoOrdem.CONFIGURACAO, Dificuldade.NORMAL, 30.00),
    CONFIGURACAO_DIFICIL(TipoOrdem. CONFIGURACAO, Dificuldade.DIFICIL, 45.00),
    UPGRADE_NORMAL(TipoOrdem. UPGRADE, Dificuldade.NORMAL, 95.00),
    UPGRADE_DIFICIL(TipoOrdem. UPGRADE, Dificuldade.DIFICIL, 110.00);

    private TipoOrdem tipoOrdem;
    private Dificuldade dificuldade;
    private double preco;

    private PrecoBase(TipoOrdem tipoOrdem, Dificuldade dificuldade, double preco){
        this.tipoOrdem = tipoOrdem;
        this.dificuldade = dificuldade;
        this.preco = preco;

    }

    public TipoOrdem getTipoOrdem() {
        return tipoOrdem;
    }

    public Dificuldade getdificuldade() {
        return dificuldade;
    }

    public double getPreco() {
        return preco;
    }

    public static PrecoBase getPrecoBase(TipoOrdem tipoOrdem, Dificuldade dificuldade){
        if(tipoOrdem == TipoOrdem.MANUTENCAO && dificuldade == Dificuldade.NORMAL){
            return MANUTENCAO_NORMAL;

        }else if(tipoOrdem == TipoOrdem.MANUTENCAO && dificuldade == Dificuldade.DIFICIL){
            return MANUTENCAO_DIFICIL;

        }else if(tipoOrdem == TipoOrdem.CONFIGURACAO && dificuldade == Dificuldade.NORMAL){
            return CONFIGURACAO_NORMAL;

        }else if(tipoOrdem == TipoOrdem.CONFIGURACAO && dificuldade == Dificuldade.DIFICIL){
            return  CONFIGURACAO_DIFICIL;

        }else if(tipoOrdem == TipoOrdem.UPGRADE && dificuldade == Dificuldade.NORMAL){
            return  UPGRADE_NORMAL;

        }else if(tipoOrdem == TipoOrdem.UPGRADE && dificuldade == Dificuldade.DIFICIL){
            return UPGRADE_DIFICIL;

        }else{
            return null;
        }
    }
}

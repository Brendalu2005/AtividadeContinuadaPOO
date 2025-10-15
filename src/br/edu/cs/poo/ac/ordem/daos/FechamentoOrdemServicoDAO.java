package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.FechamentoOrdemServico;
import java.io.Serializable;

public class FechamentoOrdemServicoDAO extends DAOGenerico {

    public FechamentoOrdemServicoDAO() {
        super(FechamentoOrdemServico.class);
    }

    public FechamentoOrdemServico buscar(String numeroOrdemServico) {
        return (FechamentoOrdemServico) cadastroObjetos.buscar(numeroOrdemServico);
    }

    public boolean incluir(FechamentoOrdemServico fechamento) {
        String numero = fechamento.getNumeroOrdemServico();
        if (buscar(numero) == null) {
            cadastroObjetos.incluir(fechamento, numero);
            return true;
        }
        return false;
    }

    public boolean alterar(FechamentoOrdemServico fechamento) {
        String numero = fechamento.getNumeroOrdemServico();
        if (buscar(numero) != null) {
            cadastroObjetos.alterar(fechamento, numero);
            return true;
        }
        return false;
    }

    public boolean excluir(String numeroOrdemServico) {
        if (buscar(numeroOrdemServico) != null) {
            cadastroObjetos.excluir(numeroOrdemServico);
            return true;
        }
        return false;
    }

    public FechamentoOrdemServico[] buscarTodos() {
        Serializable[] ret = cadastroObjetos.buscarTodos();
        FechamentoOrdemServico[] fechamentos = new FechamentoOrdemServico[ret.length];
        for (int i = 0; i < ret.length; i++) {
            fechamentos[i] = (FechamentoOrdemServico) ret[i];
        }
        return fechamentos;
    }
}
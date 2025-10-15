package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import java.io.Serializable;

public class DesktopDAO extends DAOGenerico {

    public DesktopDAO() {
        super(Desktop.class);
    }

    private String getIdentificador(Desktop desktop) {
        return desktop.getIdTipo() + desktop.getSerial();
    }

    public Desktop buscar(String id) {
        return (Desktop) cadastroObjetos.buscar(id);
    }

    public boolean incluir(Desktop desktop) {
        String id = getIdentificador(desktop);
        if (buscar(id) == null) {
            cadastroObjetos.incluir(desktop, id);
            return true;
        }
        return false;
    }

    public boolean alterar(Desktop desktop) {
        String id = getIdentificador(desktop);
        if (buscar(id) != null) {
            cadastroObjetos.alterar(desktop, id);
            return true;
        }
        return false;
    }

    public boolean excluir(String id) {
        if (buscar(id) != null) {
            cadastroObjetos.excluir(id);
            return true;
        }
        return false;
    }

    public Desktop[] buscarTodos() {
        Serializable[] ret = cadastroObjetos.buscarTodos();
        Desktop[] desktops = new Desktop[ret.length];
        for (int i = 0; i < ret.length; i++) {
            desktops[i] = (Desktop) ret[i];
        }
        return desktops;
    }
}
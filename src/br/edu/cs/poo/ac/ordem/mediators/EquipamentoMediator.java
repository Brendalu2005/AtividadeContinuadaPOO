package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.ordem.daos.DesktopDAO;
import br.edu.cs.poo.ac.ordem.daos.NotebookDAO;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.ListaString;
import br.edu.cs.poo.ac.utils.StringUtils;

public class EquipamentoMediator {
    private static EquipamentoMediator instancia;
    private DesktopDAO desktopDAO = new DesktopDAO();
    private NotebookDAO notebookDAO = new NotebookDAO();
    private EquipamentoMediator() {
    }
    public static EquipamentoMediator getInstancia(){
        if(instancia==null){
            instancia = new EquipamentoMediator();
        }
        return instancia;
    }
    public ResultadoMediator incluirDesktop(Desktop desk) {
        ResultadoMediator resultadoValidacao = validarDesktop(desk);
        if(!resultadoValidacao.isValidado()){
            return resultadoValidacao;
        }
        String idCompleto = desk.getIdTipo() + desk.getSerial();
        if(desktopDAO.buscar(idCompleto) != null){
            ListaString erro = new ListaString();
            erro.adicionar("Serial do desktop já existente");
            return new ResultadoMediator(true, false, erro);
        }
        boolean incluiu = desktopDAO.incluir(desk);
        return new ResultadoMediator( true, incluiu, new ListaString());
    }
    public ResultadoMediator alterarDesktop(Desktop desk) {
        ResultadoMediator resultadoValidacao = validarDesktop(desk);
        if(!resultadoValidacao.isValidado()){
            return resultadoValidacao;
        }
        String idCompleto = desk.getIdTipo() + desk.getSerial();
        if(desktopDAO.buscar(idCompleto) == null){
            ListaString erro = new ListaString();
            erro.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erro);
        }
        boolean alterou = desktopDAO.alterar(desk);
        return new ResultadoMediator(true, alterou, new ListaString());
    }
    public ResultadoMediator incluirNotebook(Notebook note) {
        ResultadoMediator resultadovalidado = validarNotebook(note);
        if(!resultadovalidado.isValidado()){
            return resultadovalidado;
        }
        String idCompleto = note.getIdTipo() + note.getSerial();
        if(notebookDAO.buscar(idCompleto) != null){
            ListaString erro = new ListaString();
            erro.adicionar("Serial do notebook já existente");
            return new ResultadoMediator(true, false, erro);
        }
        boolean incluiu = notebookDAO.incluir(note);
        return new ResultadoMediator( true, incluiu, new ListaString());
    }
    public ResultadoMediator alterarNotebook(Notebook note) {
        ResultadoMediator resultadoValidacao = validarNotebook(note);
        if(!resultadoValidacao.isValidado()){
            return resultadoValidacao;
        }
        String idCompleto = note.getIdTipo() + note.getSerial();
        if(notebookDAO.buscar(idCompleto) == null){
            ListaString erro = new ListaString();
            erro.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erro);
        }
        boolean alterou = notebookDAO.alterar(note);
        return new ResultadoMediator(true, alterou, new ListaString());
    }
    public ResultadoMediator excluirNotebook(String idTipoSerial) {
        if(StringUtils.estaVazia(idTipoSerial)){
            ListaString erro = new ListaString();
            erro.adicionar("Id do tipo + serial do notebook não informado");
            return new ResultadoMediator(false, false, erro);
        }

        if(notebookDAO.buscar(idTipoSerial)==null){
            ListaString erro = new ListaString();
            erro.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erro);
        }

        boolean excluiu = notebookDAO.excluir(idTipoSerial);
        return new ResultadoMediator(true, excluiu, new ListaString());
    }
    public ResultadoMediator excluirDesktop(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            ListaString erro = new ListaString();
            erro.adicionar("Id do tipo + serial do desktop não informado");
            return new ResultadoMediator(false, false, erro);
        }

        if (desktopDAO.buscar(idTipoSerial) == null) {
            ListaString erro = new ListaString();
            erro.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erro);
        }else {

            boolean excluiu = desktopDAO.excluir(idTipoSerial);
            return new ResultadoMediator(true, excluiu, new ListaString());
        }
    }
    public Notebook buscarNotebook(String idTipoSerial) {
        if(StringUtils.estaVazia(idTipoSerial)){
            return null;
        }
        return notebookDAO.buscar(idTipoSerial);
    }
    public Desktop buscarDesktop(String idTipoSerial) {
        if(StringUtils.estaVazia(idTipoSerial)){
            return null;
        }
        return desktopDAO.buscar(idTipoSerial);
    }
    public ResultadoMediator validarDesktop(Desktop desk) {
        if (desk == null) {
            ListaString mensagensErro = new ListaString();
            mensagensErro.adicionar("Desktop não informado");
            return new ResultadoMediator(false, false, mensagensErro);
        }
        DadosEquipamento dados = new DadosEquipamento(
                desk.getSerial(),
                desk.getDescricao(),
                desk.isEhNovo(),
                desk.getValorEstimado()
        );
        return validar(dados);
    }
    public ResultadoMediator validarNotebook(Notebook note) {
        if (note == null) {
            ListaString mensagensErro = new ListaString();
            mensagensErro.adicionar("Notebook não informado");
            return new ResultadoMediator(false, false, mensagensErro);
        }
        DadosEquipamento dados = new DadosEquipamento(
                note.getSerial(),
                note.getDescricao(),
                note.isEhNovo(),
                note.getValorEstimado()
        );
        return validar(dados);
    }
    public ResultadoMediator validar(DadosEquipamento equip) {
        ListaString mensagensErro = new ListaString();

        if (equip == null) {
            mensagensErro.adicionar("Dados básicos do equipamento não informados");
            return new ResultadoMediator(false, false, mensagensErro);
        }
        if (StringUtils.estaVazia(equip.getDescricao())) {
            mensagensErro.adicionar("Descrição não informada");
        } else {
            String descricao = equip.getDescricao().trim();
            if (StringUtils.tamanhoMenor(descricao, 10)) {
                mensagensErro.adicionar("Descrição tem menos de 10 caracteres");
            }
            if (StringUtils.tamanhoExcedido(descricao, 150)) {
                mensagensErro.adicionar("Descrição tem mais de 150 caracteres");
            }
        }
        if (StringUtils.estaVazia(equip.getSerial())) {
            mensagensErro.adicionar("Serial não informado");
        }
        if (equip.getValorEstimado() <= 0) {
            mensagensErro.adicionar("Valor estimado menor ou igual a zero");
        }
        boolean validado = mensagensErro.tamanho() == 0;
        return new ResultadoMediator(validado, false, mensagensErro);
    }
}
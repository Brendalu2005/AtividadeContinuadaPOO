package br.edu.cs.poo.ac.ordem.entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
public class OrdemServico implements Serializable {
    private Cliente cliente;
    private PrecoBase precoBase;
    private Notebook notebook;
    private Desktop desktop;
    private LocalDateTime dataHoraAbertura;
    private int prazoEmDias;
    private double valor;

    public LocalDate getDataEstimadaEntrega(){
        return dataHoraAbertura.toLocalDate().plusDays(prazoEmDias);
    }
    public String getNumero() {
        String prefixoEquipamento = "";
        if (notebook != null) {
            prefixoEquipamento = notebook.getIdTipo();
        } else if (desktop != null) {
            prefixoEquipamento = desktop.getIdTipo();
        }
        int mes = dataHoraAbertura.getMonthValue();
        int ano = dataHoraAbertura.getYear();
        int dia = dataHoraAbertura.getDayOfMonth();
        int hora = dataHoraAbertura.getHour();
        int min = dataHoraAbertura.getMinute();
        String dataConcatenada = String.format("%04d%02d%02d%02d%02d", ano, mes, dia, hora, min);
        if (cliente.getCpfCnpj().length() == 11) {
            return prefixoEquipamento + dataConcatenada + "000" + cliente.getCpfCnpj();
        } else if (cliente.getCpfCnpj().length() == 14) {
            return prefixoEquipamento + dataConcatenada + cliente.getCpfCnpj();
        }
        return null;
    }
}
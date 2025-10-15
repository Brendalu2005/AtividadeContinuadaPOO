package br.edu.cs.poo.ac.ordem.entidades;



public enum Dificuldade {
    NORMAL(1,"Normal"),
    DIFICIL(2,"Difícil");

    private int codigo;
    private String nome;

    private Dificuldade(int codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getCodigo(){
        return codigo;
    }
    public String getNome(){
        return nome;
    }
    public static Dificuldade getDificuldade(int codigo){
        switch(codigo){
            case 1:
                return NORMAL;

            case 2:
                return DIFICIL;

            default:
                return null;
        }
    }
}


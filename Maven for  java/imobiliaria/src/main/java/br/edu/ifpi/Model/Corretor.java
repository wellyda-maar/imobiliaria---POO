package br.edu.ifpi.Model;

public class Corretor extends Pessoa {
    private String creci;

    public Corretor() {
        super();
    }

    public Corretor(String nome, String cpf, String creci) {
        super(nome, cpf);
        this.creci = creci;
    }

    public String getCreci(){
        return creci;
    }

    public void setCreci(String creci) {
        this.creci = creci;
    }
}
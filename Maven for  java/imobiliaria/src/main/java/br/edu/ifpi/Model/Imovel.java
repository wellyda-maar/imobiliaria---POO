package br.edu.ifpi.Model;

public abstract class Imovel implements Negociavel {
    private int id;
    private Endereco endereco;
    private double valor;
    private boolean disponivel;

    public Imovel() {
    }

    public Imovel(int id, Endereco endereco, double valor) {
        this.id = id;
        this.endereco = endereco;
        this.valor = valor;
        this.disponivel = true;
    }

    public Imovel(int id, String logradouro, double valor) {
        this.id = id;
        this.endereco = new Endereco(logradouro, "", "", "", "");
        this.valor = valor;
        this.disponivel = true;
    }

    public int getId(){
        return id;
    }

    public Endereco getEndereco(){
        return endereco;
    }

    public double getValor(){
        return valor;
    }

    public boolean getDisponivel(){
        return disponivel;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }

    public abstract String getTipoImovel();

    public void exibirDetalhes() {
        System.out.println("ID: " + id);
        System.out.println("Endereço: " + endereco);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Disponível: " + disponivel);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
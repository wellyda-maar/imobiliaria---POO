package br.edu.ifpi.Model;

import br.edu.ifpi.Enumerates.TipoContrato;

public class Apartamento extends Imovel {
    private static final double PERCENTUAL_COMISSAO = 0.05; // 5%

    private int andar;
    private int numero;
    private double taxaCondominio;
    private boolean elevador;

    public Apartamento() {
        super();
    }

    public Apartamento(int id, Endereco endereco, double valor, int andar, int numero, double taxaCondominio, boolean elevador) {
        super(id, endereco, valor);
        this.andar = andar;
        this.numero = numero;
        this.taxaCondominio = taxaCondominio;
        this.elevador = elevador;
    }

    public int getAndar() { return andar; }
    public void setAndar(int andar) { this.andar = andar; }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public double getTaxaCondominio() { return taxaCondominio; }
    public void setTaxaCondominio(double taxaCondominio) { this.taxaCondominio = taxaCondominio; }
    public boolean isElevador() { return elevador; }
    public void setElevador(boolean elevador) { this.elevador = elevador; }

    @Override
    public String getTipoImovel() {
        return "Apartamento";
    }

    @Override
    public Contrato vender(Cliente cliente, Corretor corretor) {
        if (!getDisponivel()) {
            System.out.println("Apartamento #" + getId() + " nao esta disponivel para venda.");
            return null;
        }
        setDisponivel(false);
        Contrato contrato = new Contrato();
        contrato.setId(getId());
        contrato.setTipoContrato(TipoContrato.VENDA);
        contrato.setCliente(cliente);
        contrato.setCorretor(corretor);
        contrato.setImovel(this);
        contrato.setValorTotal(getValor());
        contrato.setAtivo(true);
        return contrato;
    }

    @Override
    public Contrato alugar(Cliente cliente, Corretor corretor) {
        if (!getDisponivel()) {
            System.out.println("Apartamento #" + getId() + " nao esta disponivel para aluguel.");
            return null;
        }
        setDisponivel(false);
        Contrato contrato = new Contrato();
        contrato.setId(getId());
        contrato.setTipoContrato(TipoContrato.ALUGUEL);
        contrato.setCliente(cliente);
        contrato.setCorretor(corretor);
        contrato.setImovel(this);
        contrato.setValorTotal(getValor());
        contrato.setAtivo(true);
        return contrato;
    }

    @Override
    public double calcularComissao() {
        return getValor() * PERCENTUAL_COMISSAO;
    }

    @Override
    public String toString() {
        return "Apartamento #" + getId() + " | Andar: " + andar + " | Nº: " + numero +
               " | Condomínio: R$" + taxaCondominio + " | Elevador: " + (elevador ? "Sim" : "Não");
    }
}
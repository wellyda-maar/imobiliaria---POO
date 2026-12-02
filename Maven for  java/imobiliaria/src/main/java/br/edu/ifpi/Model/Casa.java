package br.edu.ifpi.Model;

import br.edu.ifpi.Enumerates.TipoContrato;

public class Casa extends Imovel {
    private static final double PERCENTUAL_COMISSAO = 0.06; // 6%

    private int numeroQuartos;

    public Casa() {
        super();
    }

    public Casa(int id, String logradouro, double valor, int quartos) {
        super(id, logradouro, valor);
        this.numeroQuartos = quartos;
    }

    public int getNumeroQuartos() {
        return numeroQuartos;
    }

    public void setNumeroQuartos(int numeroQuartos) {
        this.numeroQuartos = numeroQuartos;
    }

    @Override
    public String getTipoImovel() {
        return "Casa";
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Casa #" + getId()
                + " | Quartos: " + numeroQuartos
                + " | Endereco: " + getEndereco()
                + " | Valor: R$ " + getValor()
                + " | Disponivel: " + getDisponivel());
    }

    @Override
    public Contrato vender(Cliente cliente, Corretor corretor) {
        if (!getDisponivel()) {
            System.out.println("Casa #" + getId() + " nao esta disponivel para venda.");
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
            System.out.println("Casa #" + getId() + " nao esta disponivel para aluguel.");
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
}
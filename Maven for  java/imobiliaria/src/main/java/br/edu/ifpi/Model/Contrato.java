package br.edu.ifpi.Model;

import br.edu.ifpi.Enumerates.TipoContrato;

public class Contrato {
    private int id;
    private TipoContrato tipoContrato;
    private Cliente cliente;
    private Corretor corretor;
    private Imovel imovel;
    private double valorTotal;
    private String dataInicio;
    private String dataFim;
    private boolean ativo;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public TipoContrato getTipoContrato() { return tipoContrato; }
    public void setTipoContrato(TipoContrato tipoContrato) { this.tipoContrato = tipoContrato; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Corretor getCorretor() { return corretor; }
    public void setCorretor(Corretor corretor) { this.corretor = corretor; }
    public Imovel getImovel() { return imovel; }
    public void setImovel(Imovel imovel) { this.imovel = imovel; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public String getDataInicio() { return dataInicio; }
    public void setDataInicio(String dataInicio) { this.dataInicio = dataInicio; }
    public String getDataFim() { return dataFim; }
    public void setDataFim(String dataFim) { this.dataFim = dataFim; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public void imprimir() {
        System.out.println("---- CONTRATO ----");
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + tipoContrato);
        System.out.println("Cliente: " + cliente.getNome() + " - CPF: " + cliente.getCpf());
        System.out.println("Corretor: " + corretor.getNome() + " - CRECI: " + corretor.getCreci());
        System.out.println("Imóvel: " + imovel.getTipoImovel());
        System.out.println("Valor: R$ " + valorTotal);
        System.out.println("Ativo: " + (ativo ? "Sim" : "Não"));
    }

    @Override
    public String toString() {
        return "Contrato #" + id + " | " + tipoContrato + " | Cliente: " + cliente.getNome() +
               " | Corretor: " + corretor.getNome() + " | Imóvel: " + imovel.getTipoImovel() +
               " | Valor: R$" + valorTotal + " | Ativo: " + (ativo ? "Sim" : "Não");
    }
}
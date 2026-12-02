package br.edu.ifpi.Model;

public interface Negociavel {
    Contrato vender(Cliente cliente, Corretor corretor);
    Contrato alugar(Cliente cliente, Corretor corretor);
    double calcularComissao();
}


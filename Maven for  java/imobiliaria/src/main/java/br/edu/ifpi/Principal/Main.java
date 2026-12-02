package br.edu.ifpi.Principal;

import br.edu.ifpi.Model.Casa;
import br.edu.ifpi.Model.Cliente;
import br.edu.ifpi.Model.Contrato;
import br.edu.ifpi.Model.Corretor;
import br.edu.ifpi.Persistencia.ClienteDAO;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Maria Silva", "123.456.789-00", "maria@email.com");
        Corretor corretor = new Corretor("João Souza", "987.654.321-00", "CRECI12345");
        Casa casa = new Casa(1, "Rua do mar", 350000.00, 3);

        System.out.println("---- DADOS DO IMÓVEL ----");
        casa.exibirDetalhes();

        Contrato contrato = casa.vender(cliente, corretor);

        System.out.println();
        contrato.imprimir();

        System.out.println();
        System.out.println("Comissão do corretor: R$ " + casa.calcularComissao());

        // ---- Persistência com JPA/MySQL ----
        System.out.println();
        System.out.println("---- SALVANDO CLIENTE NO BANCO ----");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);
        System.out.println("Cliente salvo com sucesso!");

        Cliente encontrado = clienteDAO.buscarPorCpf("123.456.789-00");
        if (encontrado != null) {
            System.out.println("Cliente encontrado: " + encontrado);
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }
}
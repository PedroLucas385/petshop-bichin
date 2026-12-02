//Controller que realiza a ligação entre as camadas do Cliente

package controller;

import model.Cliente;
import repository.ClienteRepository;

import java.util.ArrayList;

public class ClienteController {
    private ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    // Busca e retorna um cliente pelo ID
    public Cliente buscar(int id){
        return repository.buscarPorId(id);
    }

    // Retorna a lista de clientes cadastrados
    public ArrayList<Cliente> listar(){
        return repository.listar();
    }

    // Remove um cliente pelo ID
    public boolean remover(int id){
        return repository.remover(id);
    }

    // Cria e cadastra um novo cliente no repositório
    public void adicionar(int id, String nome, String telefone) {
        Cliente cliente = new Cliente(id, nome, telefone);
        this.repository.adicionar(cliente);
    }
}

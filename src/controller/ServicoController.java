
//Controller que realiza a ligação entre as camadas do Serviço

package controller;

import model.Servico;
import model.ServicoExterno;
import model.ServicoInterno;
import repository.ServicoRepository;

import java.util.ArrayList;

public class ServicoController {
    private ServicoRepository repository;

    public ServicoController(ServicoRepository repository) {
        this.repository = repository;
    }

    // Remove um serviço pelo ID
    public boolean remover(int id){
        return repository.remover(id);
    }

    // Cria e cadastra um serviço interno ou externo no repositório
    public void adicionar(int id, String descricao, double valor, String responsavel, double valorTerceirizado) {
        Servico servico;
        if (responsavel == null || responsavel.isBlank()) {
            servico = new ServicoExterno(
                    id, descricao, valor, valorTerceirizado);
        }
        else {
            servico = new ServicoInterno(
                    id, descricao, valor, responsavel);
        }
        this.repository.adicionar(servico);
    }

    // Retorna a lista de serviços cadastrados
    public ArrayList<Servico> listar(){
        return repository.listar();
    }

    // Busca e retorna um serviço pelo ID
    public Servico buscar(int id){
        return repository.buscarPorId(id);
    }

}

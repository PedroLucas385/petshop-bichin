// Controller que realiza a ligação entre as camadas do Serviço Prestado
package controller;

import model.Cliente;
import model.Pet;
import model.Servico;
import model.ServicoPrestado;
import repository.PetRepository;
import repository.ServicoPrestadoRepository;
import repository.ServicoRepository;
import service.ServicoPrestadoService;

import java.time.LocalDate;
import java.util.ArrayList;

public class ServicoPrestadoController {
    private PetRepository repositoryPet;
    private ServicoRepository repositoryServico;
    private ServicoPrestadoService service;

    // Construtor que recebe os repositorios por injecao de dependencia
    public ServicoPrestadoController(ServicoPrestadoService service, PetRepository repositoryPet, ServicoRepository repositoryServico) {
        this.service = service;
        this.repositoryPet = repositoryPet;
        this.repositoryServico = repositoryServico;
    }

    // Retorna o maior valor cobrado em atendimentos de um cliente
    public double maiorValorPorCliente(Cliente cliente) {
        return service.maiorValorPorCliente(cliente);
    }

    // Remove um serviço prestado pelo ID
    public boolean remover(int id) {
        return service.remover(id);
    }

    // Busca e retorna um serviço prestado pelo ID
    public ServicoPrestado buscar(int id) {
        return service.buscarPorID(id);
    }

    // Busca os pets atendidos a partir do nome do dono
    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return service.buscarBichosPorNomeDono(nome);
    }

    // Busca serviços prestados realizados dentro de um período de datas
    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return service.buscarPorPeriodo(inicio, fim);
    }

    // Registra um novo serviço prestado vinculando pet e serviço existentes
    public boolean adicionar(int id, int idPet, int idServico, double valor, LocalDate data) {
        Pet pet = this.repositoryPet.buscarPorId(idPet);
        Servico servico = this.repositoryServico.buscarPorId(idServico);

        if (pet != null && servico != null) {
            ServicoPrestado sp = new ServicoPrestado(id, pet, servico, valor, data);
            return this.service.adicionar(sp);
        } else {
            System.out.println("Erro: Pet ou Serviço não encontrado.");
            return false;
        }
    }

    // Altera um serviço prestado existente pelo ID
    public boolean alterar(int id, ServicoPrestado sp) {
        return this.service.alterar(id, sp);
    }

    // Busca o histórico de serviços prestados para um cliente
    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return service.buscarPorCliente(cliente);
    }

    // Retorna a lista de todos os serviços prestados
    public ArrayList<ServicoPrestado> listar() {
        return service.listar();
    }
}
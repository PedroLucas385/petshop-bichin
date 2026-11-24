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

    public double maiorValorPorCliente(Cliente cliente) {
        return service.maiorValorPorCliente(cliente);
    }

    public boolean remover(int id) {
        return service.remover(id);
    }

    public ServicoPrestado buscar(int id) {
        return service.buscarPorID(id);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return service.buscarBichosPorNomeDono(nome);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return service.buscarPorPeriodo(inicio, fim);
    }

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

    public boolean alterar(int id, ServicoPrestado sp) {
        return this.service.alterar(id, sp);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return service.buscarPorCliente(cliente);
    }

    public ArrayList<ServicoPrestado> listar() {
        return service.listar();
    }
}
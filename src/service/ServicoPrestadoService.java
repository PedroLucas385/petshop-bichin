package service;

import model.Cliente;
import model.Pet;
import model.ServicoPrestado;
import repository.ServicoPrestadoRepository;

import java.time.LocalDate;
import java.util.ArrayList;

// Camada de serviço responsável pelas regras de negócio de serviços prestados
public class ServicoPrestadoService {
    private ServicoPrestadoRepository repository;

    public ServicoPrestadoService() {
    }

    public ServicoPrestadoService(ServicoPrestadoRepository repository) {
        this.repository = repository;
    }

    // Adicionar com regra de validação
    public boolean adicionar(ServicoPrestado sp) {
        if (sp.getData().isBefore(LocalDate.now())) {
            System.out.println("Erro: Não é permitido registrar serviços no passado!");
            return false;
        }
        if (sp.getvalorCobrado() < 0) {
            System.out.println("Erro: Não é permitido valores negativos!");
            return false;
        }
        this.repository.adicionar(sp);
        return true;
    }

    // Valida e altera um serviço prestado existente pelo ID
    public boolean alterar(int id, ServicoPrestado sp){
        if (sp.getData().isBefore(LocalDate.now()) || sp.getvalorCobrado() < 0) {
            return false;
        }
        return this.repository.alterar(id, sp);
    }

    // Retorna a lista de todos os serviços prestados
    public ArrayList<ServicoPrestado> listar() {
        return  this.repository.listar();
    }

    // Busca e retorna um serviço prestado pelo ID
    public ServicoPrestado buscarPorID(int id){
        return this.repository.buscarPorId(id);
    }

    // Remove um serviço prestado pelo ID
    public boolean remover(int id){
        return this.repository.remover(id);
    }

    // Busca serviços prestados realizados dentro de um período de datas
    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return this.repository.buscarPorPeriodo(inicio, fim);
    }

    // Busca os pets atendidos a partir do nome do dono
    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return this.repository.buscarBichosPorNomeDono(nome);
    }

    // Busca o histórico de serviços prestados para um cliente
    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return this.repository.buscarPorCliente(cliente);
    }

    // Retorna o maior valor cobrado em atendimentos de um cliente
    public double maiorValorPorCliente(Cliente cliente) {
        return this.repository.maiorValorPorCliente(cliente);
    }

}
